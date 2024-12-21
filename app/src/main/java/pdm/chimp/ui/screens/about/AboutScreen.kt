package pdm.chimp.ui.screens.about

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.about.components.AuthorInfoView
import pdm.chimp.ui.screens.shared.components.IconButton
import pdm.chimp.ui.screens.shared.components.ScreenTitle
import pdm.chimp.ui.theme.DarkBlueBackground


const val IMAGE_PADDING = 8
private val githubRepoUrl = Uri.parse("https://github.com/isel-leic-pdm/project-2024-g32")

const val ABOUT_TITLE_TAG = "title"
const val ABOUT_GITHUB_REPO_TAG = "githubRepo"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    onOpenUrl: (Uri) -> Unit,
    onSendEmail: (String) -> Unit,
    onGoBack: () -> Unit
) {
    ChimpScreen {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().testTag(ABOUT_TITLE_TAG)
        ) {

            TopAppBar(
                title = { Text("About Us") },
                navigationIcon = {
                    IconButton(
                        onClick = { onGoBack() },
                        painter = painterResource(id = R.drawable.icon_left_arrow),
                        contentDescription = "Menu",
                        modifier = Modifier.size(36.dp),
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkBlueBackground,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White,

                    ),
                modifier = Modifier.fillMaxWidth()
            )
            ScreenTitle(title = stringResource(R.string.about_title))
            authors.forEach { author ->
                AuthorInfoView(
                    author = author,
                    onSendEmail = onSendEmail,
                    onOpenUrl = onOpenUrl
                )
            }

            Text(text = stringResource(R.string.about_repoGithub_text))
            Image(
                painter = painterResource(
                    if (isSystemInDarkTheme())
                        R.drawable.icon_github_light
                    else
                        R.drawable.icon_github_dark
                ),
                contentDescription = stringResource(R.string.about_githubLogo_contentDescription),
                modifier = Modifier
                    .clickable { onOpenUrl(githubRepoUrl) }
                    .padding(IMAGE_PADDING.dp)
                    .testTag(ABOUT_GITHUB_REPO_TAG)
            )

        }
    }
}

@Preview
@Composable
private fun AboutScreenPreview() {
    AboutScreen(
        onOpenUrl = {},
        onSendEmail = {},
        onGoBack = {}
    )
}