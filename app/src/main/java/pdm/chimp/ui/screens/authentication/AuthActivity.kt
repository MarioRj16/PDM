package pdm.chimp.ui.screens.authentication

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import pdm.chimp.DependenciesContainer
import pdm.chimp.domain.AuthState
import pdm.chimp.domain.IOState
import pdm.chimp.domain.UserInfo
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.home.HomeActivity
import pdm.chimp.ui.screens.home.HomeActivity.Companion.createIntent
import pdm.chimp.ui.screens.shared.components.ErrorPopup

class AuthActivity: ChimpsActivity(){

    companion object {
        /**
         * Navigates to the [HomeActivity] activity.
         * @param ctx the context to be used.
         * @param userInfo the user information to be passed onto the activity.
         */
        fun navigateTo(ctx: Context, userInfo: UserInfo) {
            ctx.startActivity(createIntent(ctx, userInfo))
        }
    }

   // private val dependencies by lazy { application as DependenciesContainer }
    /*
    private val viewModel by viewModels<AuthenticationViewModel> {
        AuthenticationViewModel.factory(
            dependencies.chimpService,
            dependencies.userInfoRepository,
        )
    }
     */
    private val viewModel by getViewModel(::AuthenticationViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            viewModel.ioState.collect { ioState ->
                if (ioState is IOState.Saved && ioState.value.isSuccess) {
                    android.util.Log.d("AQUI", "REDIRECTING TO HOME : ${ioState.value.getOrNull()}")

                    HomeActivity.navigateTo(this@AuthActivity, ioState.value.getOrNull()!!)
                    finish()
                }
            }
        }


        setContent {
            val ioState by viewModel.ioState.collectAsState(initial = AuthState.LoginMode())
            when (ioState){
                is AuthState.LoginMode -> {
                    LoginScreen(
                        onRedirectRegister = { viewModel.changeMode() },
                        onLogin = { username, password -> viewModel.login(username, password) }
                    )

                    (ioState as AuthState.LoginMode).getLastError()?.let { error ->
                        ErrorPopup(
                            title = "Login Error",
                            details = error.message ?: "An error occurred",
                            onDismiss =  { viewModel.clearError() }
                        )
                    }
                }
                is AuthState.SignUpMode -> {
                    RegisterScreen(
                        onRedirectLogin = { viewModel.changeMode() },
                        onRegister = { username, password, invitationCode -> viewModel.signup(username, password, invitationCode) }
                    )
                }
                is IOState.Saved, IOState.Loading, IOState.Saving -> {
                    AuthScreenLoadingView()
                }
                else -> throw IllegalStateException("Invalid state: $ioState")
            }
        }
    }
}