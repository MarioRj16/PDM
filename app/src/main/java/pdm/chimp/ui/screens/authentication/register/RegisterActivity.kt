package pdm.chimp.ui.screens.authentication.register

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.authentication.login.LoginActivity

class RegisterActivity:ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            RegisterScreen(
                onRegister = {_,_,_,_,_-> },
                onRedirectLogin ={
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                }

            )

        }
    }
}
