package pdm.chimp.ui.screens.authentication.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.authentication.register.RegisterActivity
import pdm.chimp.ui.screens.authentication.register.RegisterScreen

class LoginActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::LoginViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {

            //viewModel.events.collect{ }
        }



        setContent{
            LoginScreen(
                onRedirectRegister = {
                    val intent = Intent(this, RegisterActivity::class.java)
                    startActivity(intent)
                    },
                onLogin ={ username, password ->
                    viewModel.login(username, password)
                    }
            )

        }
    }
}
