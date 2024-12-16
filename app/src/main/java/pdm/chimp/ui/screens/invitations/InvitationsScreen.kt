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
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.PaginationFooter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InvitationsScreen(
    viewModel: InvitationsViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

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

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(top = 16.dp)
                )
            } else if (uiState.invitations.isEmpty()) {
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
                        items(uiState.invitations) { invitation ->
                            InvitationItem(
                                invitation = invitation,
                                onAccept = { viewModel.acceptInvitation(invitation.channelId) },
                                onDecline = { viewModel.declineInvitation(invitation.channelId) }
                            )
                        }
                    }
                    PaginationFooter(
                        hasPrevious = uiState.hasPrevious,
                        hasNext = uiState.hasNext,
                        currentPage = uiState.currentPage,
                        onPrevious = { viewModel.loadPreviousPage() },
                        onNext = { viewModel.loadNextPage() }
                    )
                }
            }
        }
    }
}

@Composable
fun InvitationItem(
    invitation: ChannelInvitation,
    onAccept: () -> Unit,
    onDecline: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${invitation.channelName} - ${invitation.role}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Inviter: ${invitation.inviterName}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "Invited on: ${invitation.invitedDate}",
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
        viewModel = InvitationsViewModel(),
        onBackClick = {}
    )
}
