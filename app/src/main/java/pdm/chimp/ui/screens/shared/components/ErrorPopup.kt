package pdm.chimp.ui.screens.shared.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

@Composable
fun ErrorPopup(
    tag: String? = null,
    title: String,
    details: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        modifier = if(tag == null) Modifier else Modifier.testTag(tag),
        onDismissRequest = onDismiss,
        title = {
            Text(text = title)
        },
        text = {
            Text(text = details)
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text(text = "OK")
            }
        }
    )
}
