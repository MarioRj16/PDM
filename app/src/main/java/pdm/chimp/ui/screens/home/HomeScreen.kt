package pdm.chimp.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton

private const val LOGO_MAX_WIDTH_FACTOR = 0.6f
private const val LOGO_MAX_HEIGHT_FACTOR = 0.5f
private const val BUTTON_MAX_WIDTH_FACTOR = 0.5f

private const val WELCOME_TEXT_PADDING = 14

@Composable
fun HomeScreen(
    loggedIn: Boolean,
    username: String?,
    onSearchChannelsClick: () -> Unit,
    onFetchChannelsClick: () -> Unit,
    onFetchInvitationsClick: () -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onAboutClick: () -> Unit,
    loadingState: HomeViewModel.HomeLoadingState
) {

    ChimpScreen {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            //LOGO CODE IF WE EVER CREATE ONE
/*
            Box {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = null,//stringResource(R.string.logo_content_description),
                    modifier = Modifier
                        .fillMaxWidth(LOGO_MAX_WIDTH_FACTOR)
                        .fillMaxHeight(LOGO_MAX_HEIGHT_FACTOR)
                )

                if (loadingState == HomeLoadingState.LOADING)
                    Box(modifier = Modifier.align(Alignment.BottomCenter)) {
                        LoadingSpinner()
                    }
            }

 */

            Text(
                text = if (loggedIn)
                    stringResource(R.string.home_welcome_text, username!!)
                else
                    stringResource(R.string.home_welcome_guest_text),
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth(WELCOME_TEXT_WIDTH_FACTOR)
                    .padding(bottom = WELCOME_TEXT_PADDING.dp)
            )

            IconButton(
                onClick = onFetchChannelsClick,
                enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                painter = painterResource(R.drawable.icon_fetch_channels),
                contentDescription = "",//stringResource(R.string.home_playButton_description),
                text = stringResource(R.string.home_channelsButton_text),
                modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
            )

            IconButton(
                onClick = onSearchChannelsClick,
                enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                painter = painterResource(R.drawable.icon_search),
                contentDescription = "",//stringResource(R.string.home_playButton_description),
                text = stringResource(R.string.home_searchButton_text),
                modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
            )

            IconButton(
                onClick = onFetchInvitationsClick,
                enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                painter = painterResource(R.drawable.icon_invitation),
                contentDescription = "",//stringResource(R.string.home_playButton_description),
                text = stringResource(R.string.home_invitationsButton_text),
                modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
            )

            if (!loggedIn) {
                IconButton(
                    onClick = onLoginClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                    painter = painterResource(R.drawable.icon_login),
                    contentDescription = "",//stringResource(R.string.home_loginButton_description),
                    text = stringResource(R.string.home_loginButton_text),
                    modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
                )

                IconButton(
                    onClick = onRegisterClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                    painter = painterResource(R.drawable.icon_register),
                    contentDescription = "",//stringResource(R.string.home_registerButton_description),
                    text = stringResource(R.string.home_registerButton_text),
                    modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
                )
            } else {
                IconButton(
                    onClick = onLogoutClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                    painter = painterResource(R.drawable.icon_logout),
                    contentDescription = "",//stringResource(R.string.home_logoutButton_description),
                    text = stringResource(R.string.home_logoutButton_text),
                    modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
                )

            }

            IconButton(
                onClick = onAboutClick,
                enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                painter = painterResource(R.drawable.icon_info),
                contentDescription = "",//stringResource(R.string.home_aboutButton_description),
                text = stringResource(R.string.home_about),
                modifier = Modifier.fillMaxWidth(BUTTON_MAX_WIDTH_FACTOR)
            )
        }
    }
}

private const val WELCOME_TEXT_WIDTH_FACTOR = 0.9f

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeScreen(
        loggedIn = false,
        username = null,
        onSearchChannelsClick = {},
        onFetchChannelsClick = {},
        onFetchInvitationsClick = {},
        onLoginClick = {},
        onRegisterClick = {},
        onLogoutClick = {},
        onAboutClick = {},
        loadingState = HomeViewModel.HomeLoadingState.LOADED
    )
}

@Preview
@Composable
private fun UserHomeScreenPreview() {
    HomeScreen(
        loggedIn = true,
        username = "John Doe",
        onSearchChannelsClick = {},
        onFetchChannelsClick = {},
        onFetchInvitationsClick = {},
        onLoginClick = {},
        onRegisterClick = {},
        onLogoutClick = {},
        onAboutClick = {},
        loadingState = HomeViewModel.HomeLoadingState.LOADED
    )
}