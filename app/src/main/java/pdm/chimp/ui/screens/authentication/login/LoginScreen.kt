package pdm.chimp.ui.screens.authentication.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton
import pdm.chimp.ui.screens.shared.components.ScreenTitle
import pdm.chimp.ui.screens.shared.components.PasswordTextField
import pdm.chimp.ui.theme.LightBlue

@Composable
fun LoginScreen(
    onRedirectRegister: () -> Unit,
    onLogin: (String, String) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") } // Estado compartilhado da senha

    ChimpScreen {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            ScreenTitle(title = stringResource(R.string.login_title))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                singleLine = true,
                label = { Text("Username") }
            )

            PasswordTextField(
                password = password,
                onPasswordChange = { password = it }
            )

            IconButton(
                onClick = { onLogin(username, password) },
                painter = painterResource(id = R.drawable.icon_login),
                contentDescription = "",
                text = stringResource(R.string.login_title),
                modifier = Modifier.size(90.dp)
            )

            ScreenTitle(
                title = stringResource(R.string.login_no_account),
                modifier = Modifier.offset(y = (-16).dp)
            )
            ClickableText(
                AnnotatedString(stringResource((R.string.login_redirect_register))),
                onClick = { onRedirectRegister() },
                style = MaterialTheme.typography.titleLarge.copy(
                    color = LightBlue,
                    textDecoration = TextDecoration.Underline
                ),
                modifier = Modifier.offset(y = (-16).dp)
            )
        }
    }
}


@Preview
@Composable
private fun LoginScreenPreview(){
    LoginScreen(
        onRedirectRegister = {},
        onLogin = {_,_ ->}
    )
}