package pdm.chimp.ui.screens.invitations

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.shared.ErrorView
import pdm.chimp.ui.screens.shared.LoadingView

class InvitationsActivity():ChimpsActivity() {

    private val viewModel by getViewModel ( ::InvitationsViewModel )

    @SuppressLint("StateFlowValueCalledInComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.loadInvitations()
        setContent{
            when(viewModel.uiState){
                InvitationState.LOADING -> {
                    LoadingView()
                }
                InvitationState.SUCCESS -> {
                    InvitationsScreen(
                        invitations = viewModel.invitations!!,
                        loadPreviousPage = {
                            viewModel.loadPreviousPage()
                        },
                        loadNextPage = {
                            viewModel.loadNextPage()
                        },
                        acceptInvite = { id ->
                            viewModel.acceptInvitation(id)
                        },
                        declineInvite = { id ->
                            viewModel.declineInvitation(id)
                        },
                        onBackClick = {
                            finish()
                        }
                    )
                }
                InvitationState.ERROR -> ErrorView(
                    message = "An error occurred while loading invitations",
                    onRetry = {
                        viewModel.loadInvitations()
                    }
                )
            }
        }
    }
}