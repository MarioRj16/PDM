package pdm.chimp.ui.screens.shared.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun PaginationFooter(
    hasPrevious: Boolean,
    hasNext: Boolean,
    currentPage: Int,
    tag: String? = null,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Row(
        modifier = if (tag == null) Modifier.fillMaxWidth().padding(top = 16.dp)
        else Modifier.fillMaxWidth().padding(top = 16.dp).testTag(tag),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = onPrevious,
            enabled = hasPrevious
        ) {
            Text("Previous")
        }
        Text(
            text = "Page $currentPage",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
        Button(
            onClick = onNext,
            enabled = hasNext
        ) {
            Text("Next")
        }
    }
}
