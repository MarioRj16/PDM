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
) : ChimpViewModel(chimpService) {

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

    val loadingState: HomeLoadingState
        get() = _loadingState

    val state
        get() = _state

    val isLoggedIn
        get() = _isLoggedIn

    val username
        get() = ""//TODO()


    fun loadHome(){
        _state =HomeState.LOADING_HOME

        //TODO( NEED LOGIC TO LOAD HOME
        viewModelScope.launch {
//add logic
            _state = HomeState.HOME_LOADED
        }

    }


    fun login(){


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
