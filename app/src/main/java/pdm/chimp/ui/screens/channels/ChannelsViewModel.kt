package pdm.chimp.ui.screens.channels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class ChannelsViewModel (
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository

):ChimpViewModel(preferences,chimpService){

    private var _state: ChannelsState by mutableStateOf(ChannelsState.IDLE)

    val state_channels
        get() = _state


    private var _channels: ChannelListOutputModel? by mutableStateOf(null)

    val channels
        get() = _channels

    fun loadChannels(){
        _state = ChannelsState.LOADING
        viewModelScope.launch {
            runCatching {
               chimpService.channelService.listJoinedChannels(1,Int.MAX_VALUE,preferences.getUserInfo()?.token!!)
            }.onSuccess { result ->
                _channels = result
                _state = ChannelsState.SUCCESS
            }.onFailure { result ->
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