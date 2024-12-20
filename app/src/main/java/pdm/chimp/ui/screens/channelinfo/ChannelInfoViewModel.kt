package pdm.chimp.ui.screens.channelinfo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.ui.screens.ChimpViewModel

class ChannelInfoViewModel(
        //private val sessionManager: SessionManager,
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository

): ChimpViewModel(preferences,chimpService) {
    

    fun inviteMember(channelId:Int,username: String, role:String){
        viewModelScope.launch {
            chimpService.channelService.inviteMember(
                channelId,
                username,
                role,
                preferences.getUserInfo()?.token!!
            )
        }
        }

    fun leaveChannel(channelId: Int){
        viewModelScope.launch {
            chimpService.channelService.leaveChannel(
                channelId,
                preferences.getUserInfo()?.token!!
            )
        }
    }


    enum class ChannelInfoState{
        IDLE,
        LOADING,
        ERROR,
        SUCCESS
    }
}