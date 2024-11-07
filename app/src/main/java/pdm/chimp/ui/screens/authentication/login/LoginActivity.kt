package pdm.chimp.ui.screens.authentication.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.authentication.register.RegisterActivity
import pdm.chimp.ui.screens.authentication.register.RegisterScreen

class LoginActivity:ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            LoginScreen(
                onRedirectRegister = {
                    val intent = Intent(this, RegisterActivity::class.java)
                    startActivity(intent)
                    },
                onLogin ={ username, password ->
                    //todo()
            }



            )

        }
    }
}
