package pdm.chimp.ui.screens.authentication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton
import pdm.chimp.ui.screens.shared.components.PasswordTextField
import pdm.chimp.ui.screens.shared.components.ScreenTitle
import pdm.chimp.ui.theme.LightBlue

const val REGISTER_USERNAME_TAG = "register_username"
const val REGISTER_PASSWORD_TAG = "register_password"
const val REGISTER_PASSWORD_CONFIRM_TAG = "register_password_confirm"
const val REGISTER_INVITATION_TOKEN_TAG = "register_invitation_token"

const val REGISTER_REDIRECT_LOGIN_TAG = "register_redirect_login"
const val REGISTER_BUTTON_TAG = "register_button"
const val REGISTER_ALERT_DIALOG_TAG = "register_alert_dialog"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onRegister:(String,String,String) -> Unit,
    onRedirectLogin:() -> Unit
){
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordConfirm by remember { mutableStateOf("") }
    var invitationToken by remember { mutableStateOf("") }
    var alert by remember { mutableStateOf(false) }
    ChimpScreen {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ){
            ScreenTitle(title = stringResource(R.string.register_title))

            OutlinedTextField(
                modifier = Modifier.testTag(REGISTER_USERNAME_TAG),
                value = username,
                onValueChange = {username = it},
                singleLine = true,
                label = { Text("Username") }
            )

            PasswordTextField(password = password, onPasswordChange = {password = it}, tag = REGISTER_PASSWORD_TAG)
            PasswordTextField("Confirm Password", passwordConfirm, tag = REGISTER_PASSWORD_CONFIRM_TAG) { passwordConfirm = it }

            if(alert){
                AlertDialog(
                    onDismissRequest = { alert = false },
                    title = { Text("Error:", textAlign = TextAlign.Center) },
                    text = {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    "Passwords do not match",
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.testTag(REGISTER_ALERT_DIALOG_TAG)
                                )

                                Spacer(modifier = Modifier.height(16.dp)) // Space between text and button

                                Button(onClick = { alert = false }) {
                                    Text("Close")
                                }
                            }
                        }
                    },
                    confirmButton = {} // Remove default confirm button
                )

            }


            OutlinedTextField(
                modifier = Modifier.testTag(REGISTER_INVITATION_TOKEN_TAG),
                value = invitationToken,
                onValueChange = {invitationToken = it},
                singleLine = true,
                label = { Text("InvitationToken") }
            )
            IconButton(
                onClick = {
                    if(password != passwordConfirm)
                        alert = true
                    else
                        onRegister(username,password,invitationToken)
                },
                painter = painterResource(id = R.drawable.icon_login),
                contentDescription = "",
                text = stringResource(R.string.login_title),
                modifier = Modifier.size(90.dp).testTag(REGISTER_BUTTON_TAG)
            )
            ScreenTitle(
                title = stringResource(R.string.register_already_account),
                modifier = Modifier.offset(y = (-16).dp)
            )
            ClickableText(
                AnnotatedString(stringResource((R.string.register_redirect_login))), onClick = {
                onRedirectLogin() },
                style = MaterialTheme.typography.titleLarge.copy(
                    color = LightBlue,
                    textDecoration = TextDecoration.Underline
                ),
                modifier = Modifier.offset(y = (-16).dp).testTag(REGISTER_REDIRECT_LOGIN_TAG)

            )

        }
    }
}


@Preview
@Composable
private fun RegisterScreenPreview(){
    RegisterScreen(
        onRegister = {_,_,_ -> },
        onRedirectLogin = {}
    )
}