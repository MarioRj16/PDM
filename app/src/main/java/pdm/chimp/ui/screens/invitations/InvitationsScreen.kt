package pdm.chimp.ui.screens.invitations

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.models.output.ChannelInvitationOutputModel
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.PaginationFooter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InvitationsScreen(
    uiState: InvitationsViewModel.InvitationsState ,
    invitations: InvitationsListOutputModel,
    loadPreviousPage: () -> Unit ,
    loadNextPage: () -> Unit ,
    acceptInvite: (Int) -> Unit,
    declineInvite: (Int) -> Unit ,
    onBackClick: () -> Unit
) {


    ChimpScreen {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TopAppBar(
                title = { Text("Channels") },
                navigationIcon = {
                    pdm.chimp.ui.screens.shared.components.IconButton(
                        onClick = { onBackClick() },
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
            Text(
                text = "Invitations",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )

            if (uiState== InvitationsViewModel.InvitationsState.LOADING) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(top = 16.dp)
                )
            } else if (uiState == InvitationsViewModel.InvitationsState.EMPTY) {
                Text(
                    text = "No invitations available.",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 16.dp)
                )
            } else {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyColumn(
                        modifier = Modifier.weight(1f), // Allows LazyColumn to take available space but not overlap footer
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(invitations.invitations) { invitation ->
                            InvitationItem(
                                invitation = invitation,
                                //TODO(CONFIRM IF ITS THE CHANNELINVITATION ID OR CHANNEL ID
                                onAccept = {acceptInvite(invitation.channelInvitationId) },
                                onDecline = {declineInvite(invitation.channelInvitationId) }
                            )
                        }
                    }
                    PaginationFooter(
                        hasPrevious = invitations.hasPrevious,
                        hasNext = invitations.hasNext,
                        currentPage = invitations.page,
                        onPrevious = { loadPreviousPage() },
                        onNext = { loadNextPage() }
                    )
                }
            }
        }
    }
}

@Composable
fun InvitationItem(
    invitation: ChannelInvitationOutputModel,
    onAccept: () -> Unit,
    onDecline: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${invitation.channel.channelName} - ${invitation.role}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Inviter: ${invitation.inviter.username}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "Invited on: ${invitation.createdAt}",
                style = MaterialTheme.typography.bodySmall
            )
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = onAccept,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("Accept")
                }
                Button(onClick = onDecline) {
                    Text("Decline")
                }
            }
        }
    }
}

@Preview
@Composable
fun InvitationsScreenPreview() {
    InvitationsScreen(
        uiState = InvitationsViewModel.InvitationsState.SUCCESS,
        invitations = InvitationsListOutputModel(
            hasNext = false,
            hasPrevious = false,
            page = 1,
            pageSize = 10,
            totalPages = 1,
            totalSize = 10,
            previousPage = null,
            nextPage = null,
            invitations = listOf(
                ChannelInvitationOutputModel(
                    channelInvitationId = 1,
                    role = "Owner",

                    inviter = UserOutputModel(
                        userId = 1,
                        username = "inviter"
                    ),
                    channel = pdm.chimp.models.output.ChannelOutputModel(
                        channelId = 1,
                        channelName = "Channel 1",
                        owner = UserOutputModel(
                            userId = 2,
                            username = "owner"
                        ),
                        createdAt = "2021-09-01T12:00:00",
                        isPublic = true,
                        members = pdm.chimp.models.output.MembershipListOutputModel(
                            memberships = listOf(
                                pdm.chimp.models.output.MembershipOutputModel(
                                    membershipId = 1,
                                    user = UserOutputModel(
                                        userId = 1,
                                        username = "member"
                                    ),
                                    channelId = 1,
                                    role = "Member",
                                    joinedAt = "2021-09-01T12:00:00"
                                )
                            ),
                            size = 1
                        )
                    ),
                    createdAt = "2021-09-01T12:00:00",
                    inviteeId = 1
                )
            )
        ),
        loadPreviousPage = {},
        loadNextPage = {},
        acceptInvite = {},
        declineInvite = {},
        onBackClick = {}
    )
}
