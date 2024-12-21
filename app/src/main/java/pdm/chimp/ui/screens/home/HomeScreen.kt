package pdm.chimp.ui.screens.home

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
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
private const val WELCOME_TEXT_WIDTH_FACTOR = 0.9f

@Composable
fun HomeScreen(
    loggedIn: Boolean,
    username: String,
    onSearchChannelsClick: () -> Unit,
    onFetchChannelsClick: () -> Unit,
    onCreateChannel: (String, Boolean) -> Unit,
    onFetchInvitationsClick: () -> Unit,
    onInviteUserClick: () -> String,
    onLoginClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onAboutClick: () -> Unit,
    loadingState: HomeViewModel.HomeLoadingState
) {
    var showInviteDialog by remember { mutableStateOf(false) }
    var showCreateChannelDialog by remember { mutableStateOf(false) }
    var inviteLink by remember { mutableStateOf("") }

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

            Text(
                text = if (loggedIn) stringResource(R.string.home_welcome_text) + " $username"
                else stringResource(R.string.home_welcome_guest_text),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth(WELCOME_TEXT_WIDTH_FACTOR)
                    .padding(bottom = WELCOME_TEXT_PADDING.dp)
                    .testTag(HomeScreenTags.WelcomeText)
            )

            if (!loggedIn) {
                IconButton(
                    onClick = onLoginClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                    painter = painterResource(R.drawable.icon_login),
                    contentDescription = stringResource(R.string.home_loginButton_text),
                    text = stringResource(R.string.home_loginButton_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.LoginButton),
                    iconModifier = Modifier.size(24.dp)
                )
            } else {
                IconButton(
                    onClick = onFetchChannelsClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                    painter = painterResource(R.drawable.icon_fetch_channels),
                    contentDescription = stringResource(R.string.home_channelsButton_text),
                    text = stringResource(R.string.home_channelsButton_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.FetchChannelsButton),
                    iconModifier = Modifier.size(24.dp)
                )

                IconButton(
                    onClick = onSearchChannelsClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                    painter = painterResource(R.drawable.icon_search),
                    contentDescription = stringResource(R.string.home_searchButton_text),
                    text = stringResource(R.string.home_searchButton_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.SearchChannelsButton),
                    iconModifier = Modifier.size(24.dp)
                )

                IconButton(
                    onClick = { showCreateChannelDialog = true },
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                    painter = painterResource(R.drawable.icon_plus),
                    contentDescription = stringResource(R.string.home_createChannelButton_text),
                    text = stringResource(R.string.home_createChannelButton_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.CreateChannelButton),
                    iconModifier = Modifier.size(24.dp)
                )

                IconButton(
                    onClick = onFetchInvitationsClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                    painter = painterResource(R.drawable.icon_invitation),
                    contentDescription = stringResource(R.string.home_invitationsButton_text),
                    text = stringResource(R.string.home_invitationsButton_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.FetchInvitationsButton),
                    iconModifier = Modifier.size(24.dp)
                )

                IconButton(
                    onClick = {
                        inviteLink = onInviteUserClick()
                        showInviteDialog = true
                    },
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING && loggedIn,
                    painter = painterResource(R.drawable.icon_register),
                    contentDescription = stringResource(R.string.home_invite_user_button_text),
                    text = stringResource(R.string.home_invite_user_button_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.InviteUserButton),
                    iconModifier = Modifier.size(24.dp)
                )

                IconButton(
                    onClick = onLogoutClick,
                    enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                    painter = painterResource(R.drawable.icon_logout),
                    contentDescription = stringResource(R.string.home_logoutButton_text),
                    text = stringResource(R.string.home_logoutButton_text),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(vertical = 8.dp)
                        .testTag(HomeScreenTags.LogoutButton),
                    iconModifier = Modifier.size(24.dp)
                )
            }

            IconButton(
                onClick = onAboutClick,
                enabled = loadingState != HomeViewModel.HomeLoadingState.LOADING,
                painter = painterResource(R.drawable.icon_info),
                contentDescription = stringResource(R.string.home_about),
                text = stringResource(R.string.home_about),
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .padding(vertical = 8.dp)
                    .testTag(HomeScreenTags.AboutButton),
                iconModifier = Modifier.size(24.dp)
            )
        }

        if (showInviteDialog) {
            InviteDialog(inviteLink = inviteLink, onDismiss = { showInviteDialog = false })
        }

        if (showCreateChannelDialog) {
            CreateChannelDialog(onDismiss = { showCreateChannelDialog = false }) { name, isPublic ->
                onCreateChannel(name, isPublic)
                showCreateChannelDialog = false
            }
        }
    }
}


@Composable
fun CreateChannelDialog(onDismiss: () -> Unit, onCreate: (String, Boolean) -> Unit) {
    var channelName by remember { mutableStateOf("") }
    var isPublic by remember { mutableStateOf(true) }

    AlertDialog(
        modifier = Modifier.testTag(HomeScreenTags.CreateChannelDialog),
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Create Channel")
        },
        text = {
            Column {
                Text("Enter Channel Name:")
                androidx.compose.material3.TextField(
                    value = channelName,
                    onValueChange = { channelName = it },
                    placeholder = { Text("Channel Name") },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Public")
                    RadioButton(
                        selected = isPublic,
                        onClick = { isPublic = true }
                    )

                    Text("Private")
                    RadioButton(
                        selected = !isPublic,
                        onClick = { isPublic = false }
                    )
                }
            }
        },
        confirmButton = {
            Button(onClick = { onCreate(channelName, isPublic) }) {
                Text("Create")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun InviteDialog(inviteLink: String, onDismiss: () -> Unit) {
    val clipboardManager = LocalClipboardManager.current

    AlertDialog(
        modifier = Modifier.testTag(HomeScreenTags.InviteDialog),
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Invite Token")
        },
        text = {
            Text(text = inviteLink)
        },
        confirmButton = {
            Button(onClick = {
                clipboardManager.setText(AnnotatedString(inviteLink))
                onDismiss()
            }) {
                Text(text = "copy and close")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text(text = "close")
            }
        }
    )
}

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeScreen(
        loggedIn = false,
        username = "",
        onSearchChannelsClick = {},
        onFetchChannelsClick = {},
        onCreateChannel = { _, _ -> },
        onFetchInvitationsClick = {},
        onInviteUserClick = { "" },
        onLoginClick = {},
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
        onCreateChannel = { _, _ -> },
        onFetchInvitationsClick = {},
        onInviteUserClick = { "MOCK" },
        onLoginClick = {},
        onLogoutClick = {},
        onAboutClick = {},
        loadingState = HomeViewModel.HomeLoadingState.LOADED
    )
}
