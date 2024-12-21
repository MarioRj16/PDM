package pdm.chimp.ui.screens.channels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.DEFAULT_PAGE
import pdm.chimp.DEFAULT_PAGE_SIZE_SEARCH
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class ChannelsViewModel (
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository
):ChimpViewModel(preferences,chimpService){
    private var _state: ChannelsState by mutableStateOf(ChannelsState.IDLE)
    val stateChannels
        get() = _state


    private var _channels: ChannelListOutputModel? by mutableStateOf(null)
    val channels
        get() = _channels

    fun loadChannels(){
        _state = ChannelsState.LOADING
        viewModelScope.launch {
            runCatching {
                val token = preferences.getUserInfo()?.token ?: throw IllegalArgumentException("Token not found")
                chimpService.channelService.listJoinedChannels(DEFAULT_PAGE, DEFAULT_PAGE_SIZE_SEARCH, token)
            }.onSuccess { result ->
                _channels = result
                _state = ChannelsState.SUCCESS
            }.onFailure {
                _state = ChannelsState.ERROR
            }
        }
    }

    enum class ChannelsState{
        IDLE,
        LOADING,
        ERROR,
        SUCCESS
    }
}