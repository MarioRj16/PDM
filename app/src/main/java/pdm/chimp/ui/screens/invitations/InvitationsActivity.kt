package pdm.chimp.ui.screens.invitations

import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity

class InvitationsActivity():ChimpsActivity() {

    private val viewModel by getViewModel { ::InvitationsViewModel }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            InvitationsScreen(
                invitations = viewModel.invitations,
                onBackClick = {
                    finish()
                },
                acceptInvite = { id ->
                    viewModel.acceptInvitation(id)
                },
                declineInvite = { id ->
                    viewModel.rejectInvitation(id)
                },
                uiState = viewModel.uiState,
                loadPreviousPage = {
                    viewModel.loadPreviousPage()
                },
                loadNextPage = {
                    viewModel.loadNextPage()
                }
            )
        }
    }
}