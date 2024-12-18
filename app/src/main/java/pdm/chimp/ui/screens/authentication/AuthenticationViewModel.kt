package pdm.chimp.ui.screens.authentication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.ui.screens.ChimpViewModel

open class AuthenticationViewModel(
    private val chimpService: ChimpService,
    //sessionManager: SessionManager
): ChimpViewModel(chimpService) {

    private var _state: AuthenticationState by mutableStateOf(AuthenticationState.IDLE)
    val state
        get() = _state

    protected fun executeAuthenticationRequest(
        username: String,
       // getAuthenticationResult: suspend () -> APIResult<AuthenticationOutput>
    ) {
        _state = AuthenticationState.LOADING

        //requests
    }

    enum class AuthenticationState {
        IDLE,
        LOADED,
        LOADING,
        SUCCESS
    }
}