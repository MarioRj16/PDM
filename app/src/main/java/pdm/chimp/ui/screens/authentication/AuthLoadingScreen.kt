package pdm.chimp.ui.screens.authentication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import pdm.chimp.ui.screens.shared.CustomProgressIndicator
import pdm.chimp.ui.theme.ChimpTheme
import pdm.chimp.ui.theme.Purple80

@Composable
fun AuthScreenLoadingView() {
    ChimpTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Purple80,
            /* TODO: ADD TOP AUTH BAR */
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                CustomProgressIndicator()
            }
        }
    }
}