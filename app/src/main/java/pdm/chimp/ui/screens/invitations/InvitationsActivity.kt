package pdm.chimp.ui.screens.invitations

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.shared.EmptyView
import pdm.chimp.ui.screens.shared.ErrorView
import pdm.chimp.ui.screens.shared.LoadingView

class InvitationsActivity():ChimpsActivity() {

    private val viewModel by getViewModel ( ::InvitationsViewModel )

    @SuppressLint("StateFlowValueCalledInComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.loadInvitations()
        Log.v("Invitations", "${viewModel.invitations}")

        setContent{
            when(viewModel.uiState.value){
                InvitationsState.LOADING -> {
                    LoadingView()
                }
                InvitationsState.SUCCESS -> {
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

                InvitationsState.EMPTY -> EmptyView(message = "No invitations found",)
                InvitationsState.ERROR -> ErrorView(
                    message = "An error occurred while loading invitations",
                    onRetry = {
                        viewModel.loadInvitations()
                    }
                )
            }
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
    }
}