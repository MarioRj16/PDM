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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.about.components.AuthorInfo
import pdm.chimp.ui.screens.about.components.AuthorInfoView
import pdm.chimp.ui.screens.shared.components.IconButton
import pdm.chimp.ui.screens.shared.components.ScreenTitle


const val IMAGE_PADDING = 8
private val githubRepoUrl = Uri.parse("https://github.com/isel-leic-pdm/project-2024-g32")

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
            modifier = Modifier.fillMaxSize()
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
                    containerColor = Color(0xFF001F4D), // Dark blue background color
                    titleContentColor = Color.White, // White title color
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
            )

            //GoBackButton(onClick = onBackButtonClicked)
        }
    }
}

private val authors = listOf(
    AuthorInfo(
        number = "50546",
        name = "Rafael Nicolau",
        githubLink = Uri.parse("https://github.com/Rxfa"),
        email = "A50546@alunos.isel.pt",
        imageId = R.drawable.author_rafael_nicolau
    ),
    AuthorInfo(
        number = "50561",
        name = "Mário Carvalho",
        githubLink = Uri.parse("https://github.com/MarioRj16"),
        email = "A50561@alunos.isel.pt",
        imageId = R.drawable.author_mario_carvalho
    )
)

@Preview
@Composable
private fun AboutScreenPreview() {
    AboutScreen(
        onOpenUrl = {},
        onSendEmail = {},
        onGoBack = {}
    )
}