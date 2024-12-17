package pdm.chimp.ui.screens.authentication.register

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.authentication.login.LoginActivity

class RegisterActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::RegisterViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            RegisterScreen(
                onRegister = {username, password, passwordConfirmation,invitationToken ->
                    viewModel.register(username,password,passwordConfirmation,invitationToken )
                             },
                onRedirectLogin ={
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                }

            )

        }
    }
}
