package pdm.chimp.ui.screens.channelinfo

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MembershipOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.DialogInput
import pdm.chimp.ui.screens.shared.components.ErrorPopup
import pdm.chimp.ui.screens.shared.components.IconButton


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelInfoScreen(
    currentUser: UserOutputModel,
    currentUserRole: String,
    channel: ChannelOutputModel,
    members: MembershipListOutputModel,
    onInviteMember: (String, String) -> Unit,
    onLeaveChannel: () -> Unit,
    onGoBack: () -> Unit
) {
    val context = LocalContext.current
    var showInviteDialog by remember { mutableStateOf(false) }
    var showErrorPopup by remember { mutableStateOf(false) }
    var errorTitle by remember { mutableStateOf("") }
    var errorDetails by remember { mutableStateOf("") }

    var newUsername by remember { mutableStateOf("") }
    var newUserRole by remember { mutableStateOf("Member") }

    ChimpScreen {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TopAppBar(
                title = { Text(channel.channelName) },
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(members.memberships) { member ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (member.user.userId == currentUser.userId ) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                        ) {
                            Text(text = member.user.username, style = MaterialTheme.typography.titleMedium)
                            Text(text = "Role: ${member.role}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Invite Member Button
            if (currentUserRole == "owner" || currentUserRole == "member") {
                Button(
                    onClick = { showInviteDialog = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Invite Member")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Leave Channel Button
            Button(
                onClick = {
                    try {
                        onLeaveChannel()
                        Toast.makeText(context, "You left the channel", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        errorTitle = "Leave Error"
                        errorDetails = e.message ?: "Failed to leave the channel."
                        showErrorPopup = true
                    }
                },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Leave Channel")
            }

            // Invite Dialog
            if (showInviteDialog) {
                DialogInput(
                    title = "Invite a New Member",
                    onDismiss = { showInviteDialog = false },
                    onConfirm = {
                        try {
                            onInviteMember(newUsername, newUserRole)
                            Toast.makeText(context, "$newUsername invited successfully", Toast.LENGTH_SHORT).show()
                        } catch (e: Exception) {
                            errorTitle = "Invite Error"
                            errorDetails = e.message ?: "Failed to invite the member."
                            showErrorPopup = true
                        }
                        showInviteDialog = false
                    },
                    content = {
                        Column {
                            TextField(
                                value = newUsername,
                                onValueChange = { newUsername = it },
                                label = { Text("Username") },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            DropdownMenu(
                                selectedItem = newUserRole,
                                onItemSelected = { newUserRole = it },
                                items = listOf("Member", "Viewer")
                            )
                        }
                    }
                )
            }

            // Error Popup
            if (showErrorPopup) {
                ErrorPopup(
                    title = errorTitle,
                    details = errorDetails,
                    onDismiss = { showErrorPopup = false }
                )
            }
        }
    }
}

@Composable
fun DropdownMenu(
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    items: List<String>
) {
    var expanded by remember { mutableStateOf(false) }
    Box (
        modifier = Modifier.fillMaxWidth(),

    ){

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { expanded = true }) {
            Text(text = selectedItem)
        }
        DropdownMenu(
            modifier = Modifier.fillMaxWidth(),
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun ChannelInfoScreenPreview() {
    ChannelInfoScreen(
        currentUserRole = "owner",
        currentUser = UserOutputModel(1, "User1"),
        channel = ChannelOutputModel(1, "Channel 1", UserOutputModel(1, "User1"), "", true, MembershipListOutputModel(listOf(), 0)),
        members = MembershipListOutputModel(listOf(
            MembershipOutputModel(1, UserOutputModel(1, "User1"), 1, "owner", ""),
            MembershipOutputModel(2, UserOutputModel(2, "User2"), 1, "member", ""),
            MembershipOutputModel(3, UserOutputModel(3, "User3"), 1, "viewer", ""),
            MembershipOutputModel(4, UserOutputModel(4, "User4"), 1, "member", ""),


        ), 4),
        onInviteMember = { _, _-> },
        onLeaveChannel = { },
        onGoBack = { }
    )
}
