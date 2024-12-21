package pdm.chimp.ui.screens.shared.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import pdm.chimp.R

@Composable
fun PasswordTextField(
    label: String = "Password",
    password: String,
    tag: String? = null,
    onPasswordChange: (String) -> Unit,
) {
    var passwordVisible by remember { mutableStateOf(false) }
    OutlinedTextField(
        modifier = if (tag != null) Modifier.testTag(tag) else Modifier,
        value = password,
        onValueChange = { onPasswordChange(it) },
        label = { Text(label) },
        singleLine = true,
        placeholder = { Text(label) },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        trailingIcon = {
            val painter = if (passwordVisible) painterResource(R.drawable.icon_visibility_on)
            else painterResource(R.drawable.icon_visible_off)
            val description = if (passwordVisible) "Hide password" else "Show password"

            IconButton(
                painter = painter,
                onClick = { passwordVisible = !passwordVisible },
                contentDescription = description,
                modifier = Modifier.size(25.dp)
            )
        }
    )
}
