package pdm.chimp.ui.screens.channelinfo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.ui.screens.ChimpViewModel

class ChannelInfoViewModel(
        //private val sessionManager: SessionManager,
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository

): ChimpViewModel(preferences,chimpService) {

    private var _state: ChannelInfoState by mutableStateOf(ChannelInfoState.IDLE)

    val state
        get() = _state

    fun inviteMember(username: String, role:String){
        //todo()
    }

    fun leaveChannel(){

    }


    enum class ChannelInfoState{
        IDLE,
        LOADING,
        ERROR,
        SUCCESS
    }
}