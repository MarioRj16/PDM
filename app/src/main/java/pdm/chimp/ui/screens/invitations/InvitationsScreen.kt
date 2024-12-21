package pdm.chimp.ui.screens.invitations

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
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
    invitations: InvitationsListOutputModel,
    loadPreviousPage: () -> Unit,
    loadNextPage: () -> Unit,
    acceptInvite: (Int) -> Unit,
    declineInvite: (Int) -> Unit,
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
                        modifier = Modifier
                            .size(36.dp)
                            .testTag(InvitationsScreenTags.BackButton) // Tag for Back button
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

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f) // Allows LazyColumn to take available space but not overlap footer
                        .testTag(InvitationsScreenTags.InvitationList), // Tag for LazyColumn
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(invitations.invitations) { invitation ->
                        InvitationItem(
                            invitation = invitation,
                            onAccept = { acceptInvite(invitation.channel.channelId) },
                            onDecline = { declineInvite(invitation.channel.channelId) }
                        )
                    }
                }
                PaginationFooter(
                    hasPrevious = invitations.hasPrevious,
                    hasNext = invitations.hasNext,
                    currentPage = invitations.page,
                    onPrevious = { loadPreviousPage() },
                    onNext = { loadNextPage() },
                    tag = InvitationsScreenTags.PaginationFooter
                )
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
        modifier = Modifier
            .fillMaxWidth()
            .testTag("${InvitationsScreenTags.InvitationItem}-${invitation.channel.channelId}"),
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
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .testTag("${InvitationsScreenTags.AcceptButton}-${invitation.channel.channelId}") // Tag for Accept button
                ) {
                    Text("Accept")
                }
                Button(
                    onClick = onDecline,
                    modifier = Modifier.testTag("${InvitationsScreenTags.DeclineButton}-${invitation.channel.channelId}") // Tag for Decline button
                ) {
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
        invitations = mockInvitations,
        loadPreviousPage = loadPreviousPage,
        loadNextPage = loadNextPage,
        acceptInvite = acceptInvite,
        declineInvite = declineInvite,
        onBackClick = onBackClick
    )
}
