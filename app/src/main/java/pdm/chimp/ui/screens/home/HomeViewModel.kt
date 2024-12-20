package pdm.chimp.ui.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.ui.screens.ChimpViewModel


class HomeViewModel(
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository,
) : ChimpViewModel(preferences, chimpService) {

    companion object {
        fun factory(
            chimpService: ChimpService,
            preferences: PreferencesRepository
        ) = viewModelFactory {
            HomeViewModel(chimpService, preferences)
        }
    }

    private var _loadingState by mutableStateOf(HomeLoadingState.NOT_LOADING)



    val loadingState: HomeLoadingState
        get() = _loadingState


    private var _registrationToken by mutableStateOf("")
    val registrationToken: String
        get() = _registrationToken



    fun createRegistrationToken(){
        viewModelScope.launch {
            _loadingState = HomeLoadingState.LOADING
            runCatching {
                chimpService.userService.invite(preferences.getUserInfo()!!.token)
            }.onSuccess {
                _registrationToken = it.invitationCode
                _loadingState = HomeLoadingState.LOADED
            }.onFailure {
                _loadingState = HomeLoadingState.NOT_LOADING
            }
        }
    }

    fun createChannel(name: String, isPublic:Boolean){
        viewModelScope.launch {
            _loadingState = HomeLoadingState.LOADING
            chimpService.channelService.createChannel(name,isPublic,preferences.getUserInfo()!!.token)
            _loadingState = HomeLoadingState.LOADED
        }
    }

    fun logout(){
        viewModelScope.launch {
            _isLoggedIn = false
            _username = ""
            _userId = 0
            preferences.clearUserInfo()
            loadHome()
        }
    }




    enum class HomeState {
        IDLE,
        LOADING_HOME,
        HOME_LOADED,
        LOADING_USER_HOME,
        USER_HOME_LOADED
    }


    enum class HomeLoadingState {
        NOT_LOADING,
        LOADING,
        LOADED
    }
}
