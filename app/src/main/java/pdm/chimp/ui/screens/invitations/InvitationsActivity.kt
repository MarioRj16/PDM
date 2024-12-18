package pdm.chimp.ui.screens.invitations

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity

class InvitationsActivity():ChimpsActivity() {

    private val viewModel by getViewModel ( ::InvitationsViewModel )

    @SuppressLint("StateFlowValueCalledInComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            InvitationsScreen(
                invitations = viewModel.invitations!!,
                onBackClick = {
                    finish()
                },
                acceptInvite = { id ->
                    viewModel.acceptInvitation(id)
                },
                declineInvite = { id ->
                    viewModel.declineInvitation(id)
                },
                uiState = viewModel.uiState.value,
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