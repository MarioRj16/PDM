 package pdm.chimp.ui.screens.authentication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton
import pdm.chimp.ui.screens.shared.components.ScreenTitle
import pdm.chimp.ui.screens.shared.components.PasswordTextField
import pdm.chimp.ui.theme.LightBlue

 const val LOGIN_TITLE_TAG = "ScreenTitle"
 const val LOGIN_USERNAME_TAG = "UsernameField"
 const val LOGIN_PASSWORD_TAG = "PasswordField"
 const val LOGIN_BUTTON_TAG = "LoginButton"
 const val LOGIN_NO_ACCOUNT_TITLE_TAG = "NoAccountTitle"
 const val LOGIN_REDIRECT_REGISTER_TAG = "RedirectRegisterText"

 @Composable
 fun LoginScreen(
     onRedirectRegister: () -> Unit,
     onLogin: (String, String) -> Unit
 ) {
     var username by remember { mutableStateOf("") }
     var password by remember { mutableStateOf("") }

     ChimpScreen {
         Column(
             horizontalAlignment = Alignment.CenterHorizontally,
             modifier = Modifier.fillMaxSize()
         ) {
             ScreenTitle(
                 title = stringResource(R.string.login_title),
                 modifier = Modifier.testTag(LOGIN_TITLE_TAG)
             )

             OutlinedTextField(
                 value = username,
                 onValueChange = { username = it },
                 singleLine = true,
                 label = { Text("Username") },
                 modifier = Modifier.testTag(LOGIN_USERNAME_TAG)
             )

             PasswordTextField(
                 password = password,
                 onPasswordChange = { password = it },
                 tag = LOGIN_PASSWORD_TAG
             )

             IconButton(
                 onClick = { onLogin(username, password) },
                 painter = painterResource(id = R.drawable.icon_login),
                 contentDescription = "",
                 text = stringResource(R.string.login_title),
                 modifier = Modifier
                     .size(90.dp)
                     .testTag(LOGIN_BUTTON_TAG)
             )

             ScreenTitle(
                 title = stringResource(R.string.login_no_account),
                 modifier = Modifier
                     .offset(y = (-16).dp)
                     .testTag(LOGIN_NO_ACCOUNT_TITLE_TAG)
             )

             ClickableText(
                 AnnotatedString(stringResource((R.string.login_redirect_register))),
                 onClick = { onRedirectRegister() },
                 style = MaterialTheme.typography.titleLarge.copy(
                     color = LightBlue,
                     textDecoration = TextDecoration.Underline
                 ),
                 modifier = Modifier
                     .offset(y = (-16).dp)
                     .testTag(LOGIN_REDIRECT_REGISTER_TAG)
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