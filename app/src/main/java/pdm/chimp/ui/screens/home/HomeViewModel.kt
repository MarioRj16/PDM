package pdm.chimp.ui.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield
import pdm.chimp.ui.screens.ChimpViewModel


class HomeViewModel(
   // chimpsService: ChimpService,
   // sessionManager: SessionManager
) : ChimpViewModel() {

    private var _loadingState by mutableStateOf(HomeLoadingState.NOT_LOADING)
    private var _state: HomeState by mutableStateOf(HomeState.IDLE)
    private var _isLoggedIn: Boolean by mutableStateOf(false)

    val loadingState: HomeLoadingState
        get() = _loadingState

    val state
        get() = _state

    val isLoggedIn
        get() = _isLoggedIn
/*
    val username
        get() = sessionManager.username

    /**
     * Loads the home page.
     */
    fun loadHome() {
        check(state == HOME_LINKS_LOADED) { "The view model is not in the links loaded state." }

        _state = LOADING_HOME

        launchAndExecuteRequestThrowing(
            request = { battleshipsService.getHome() },
            events = _events,
            onSuccess = {
                _state = HOME_LOADED

                if (sessionManager.isLoggedIn()) {
                    val newLinks = getLinks().links
                        .toMutableMap()
                        .also { links -> links[Rels.USER_HOME] = sessionManager.userHomeLink!! }

                    updateUserHomeLinks(Links(links = newLinks))
                    loadUserHome()
                }
            }
        )
    }

    /**
     * Loads the user home links.
     */
    fun loadUserHome() {
        check(state == USER_HOME_LINKS_LOADED) {
            "The view model is not in the user home links loaded state."
        }

        _state = LOADING_USER_HOME

        launchAndExecuteRequestThrowing(
            request = { battleshipsService.usersService.getUserHome() },
            events = _events,
            onSuccess = {
                _state = USER_HOME_LOADED
                _isLoggedIn = true
            }
        )
    }

    /**
     * Logs out the user.
     */
    fun logout() {
        check(sessionManager.isLoggedIn()) { "The user is not logged in." }

        val refreshToken = sessionManager.refreshToken
        sessionManager.clearSession()
        _isLoggedIn = false

        refreshToken ?: return

        launchAndExecuteRequest(
            request = { battleshipsService.usersService.logout(refreshToken) },
            events = _events,
            onSuccess = {},
            retryOnApiResultFailure = { false }
        )
    }

    /**
     * Navigates to the given activity.
     *
     * @param clazz the activity class to navigate to
     */
    fun <T> navigateTo(clazz: Class<T>) {
        _loadingState = LOADING

        viewModelScope.launch {
            while (state !in listOf(HOME_LOADED, USER_HOME_LOADED))
                yield()

            _events.emit(HomeEvent.Navigate(clazz))
        }
    }

    /**
     * Navigates to the given activity.
     *
     * @param T the type of the activity to navigate to
     */
    inline fun <reified T> navigateTo() {
        navigateTo(T::class.java)
    }

    /**
     * Sets the loading state to [LOADED].
     */
    fun setLoadingStateToLoaded() {
        _loadingState = LOADED
    }

    /**
     * Updates the home links.
     */
    fun updateHomeLinks() {
        super.updateLinks(Links(emptyMap()))
        _state = HOME_LINKS_LOADED
    }

    /**
     * Updates the user home links.
     *
     * @param links the new user home links
     */
    fun updateUserHomeLinks(links: Links) {
        super.updateLinks(links)
        _state = USER_HOME_LINKS_LOADED
    }
*/

    enum class HomeState {
        IDLE,
        HOME_LINKS_LOADED,
        LOADING_HOME,
        HOME_LOADED,
        USER_HOME_LINKS_LOADED,
        LOADING_USER_HOME,
        USER_HOME_LOADED
    }


    enum class HomeLoadingState {
        NOT_LOADING,
        LOADING,
        LOADED
    }
/*
    sealed class HomeEvent : Event {


        class Navigate(val clazz: Class<*>) : HomeEvent()
    }

 */
}