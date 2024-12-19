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
    private var _state: HomeState by mutableStateOf(HomeState.IDLE)
    private var _isLoggedIn: Boolean by mutableStateOf(false)
    private var _username: String by mutableStateOf("")
    private var _userId: Int by mutableStateOf(0)

    val loadingState: HomeLoadingState
        get() = _loadingState

    val state
        get() = _state

    val isLoggedIn
        get() = _isLoggedIn

    val username
        get() = _username


    fun loadHome(){
        _state =HomeState.LOADING_HOME

        viewModelScope.launch {
            preferences.getUserInfo()?.let {
                _isLoggedIn = true
                _state = HomeState.LOADING_USER_HOME
                val userInfo = chimpService.userService.home(preferences.getUserInfo()?.token!!)
                _username = userInfo.username
                _userId = userInfo.userId
            }




            _state = HomeState.HOME_LOADED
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
