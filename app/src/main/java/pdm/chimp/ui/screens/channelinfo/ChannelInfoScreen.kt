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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.domain.MembershipRole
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
    var newUserRole by remember { mutableStateOf(MembershipRole.MEMBER.role) }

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
                        modifier = Modifier
                            .size(36.dp)
                            .testTag(ChannelInfoScreenTags.GoBackButton)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF001F4D),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(ChannelInfoScreenTags.TopAppBar)
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .testTag(ChannelInfoScreenTags.MembersList),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(members.memberships) { member ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("${ChannelInfoScreenTags.MemberCard}${member.user.userId}"),
                        colors = CardDefaults.cardColors(
                            containerColor = if (member.user.userId == currentUser.userId)
                                MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                        ) {
                            Text(
                                text = member.user.username,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.testTag("${ChannelInfoScreenTags.MemberUsername}${member.user.userId}")
                            )
                            Text(
                                text = "Role: ${member.role}",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.testTag("${ChannelInfoScreenTags.MemberRole}${member.user.userId}")
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (
                currentUserRole == MembershipRole.OWNER.role ||
                currentUserRole == MembershipRole.MEMBER.role
            ) {
                Button(
                    onClick = { showInviteDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(ChannelInfoScreenTags.InviteMemberButton)
                ) {
                    Text(text = "Invite Member")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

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
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(ChannelInfoScreenTags.LeaveChannelButton)
            ) {
                Text(text = "Leave Channel")
            }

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
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag(ChannelInfoScreenTags.InviteDialogUsernameField)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            DropdownMenu(
                                selectedItem = newUserRole,
                                onItemSelected = { newUserRole = it },
                                items = listOf(MembershipRole.MEMBER.role, MembershipRole.VIEWER.role),
                                tag = ChannelInfoScreenTags.InviteDialogDropdown
                            )
                        }
                    }
                )
            }

            if (showErrorPopup) {
                ErrorPopup(
                    tag = ChannelInfoScreenTags.ErrorPopup,
                    title = errorTitle,
                    details = errorDetails,
                    onDismiss = { showErrorPopup = false },
                )
            }
        }
    }
}


@Composable
fun DropdownMenu(
    selectedItem: String,
    tag: String? = null,
    onItemSelected: (String) -> Unit,
    items: List<String>
) {
    var expanded by remember { mutableStateOf(false) }
    Box (
        modifier = if(tag == null) Modifier.fillMaxWidth() else Modifier.fillMaxWidth().testTag(tag),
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
        currentUserRole = MembershipRole.OWNER.role,
        currentUser = UserOutputModel(1, "User1"),
        channel = ChannelOutputModel(1, "Channel 1", UserOutputModel(1, "User1"), "", true, MembershipListOutputModel(listOf(), 0)),
        members = MembershipListOutputModel(listOf(
            MembershipOutputModel(1, UserOutputModel(1, "User1"), 1, MembershipRole.OWNER.role, ""),
            MembershipOutputModel(2, UserOutputModel(2, "User2"), 1, MembershipRole.MEMBER.role, ""),
            MembershipOutputModel(3, UserOutputModel(3, "User3"), 1, MembershipRole.VIEWER.role, ""),
            MembershipOutputModel(4, UserOutputModel(4, "User4"), 1, MembershipRole.MEMBER.role, ""),


        ), 4),
        onInviteMember = { _, _-> },
        onLeaveChannel = { },
        onGoBack = { }
    )
}
