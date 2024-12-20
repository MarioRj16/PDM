package pdm.chimp.ui.screens.invitations

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.runBlocking
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelInvitationOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MembershipOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class InvitationsViewModel (
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository

): ChimpViewModel(preferences,chimpService) {
    private val _uiState = MutableStateFlow(InvitationsState.LOADING)
    val uiState: StateFlow<InvitationsState> = _uiState

    private val _invitations = MutableStateFlow<InvitationsListOutputModel?>(null)
    val invitations: InvitationsListOutputModel?
        get() = _invitations.value

    private val _page = MutableStateFlow(1)
    val page: Int
        get() = _page.value

    fun loadInvitations() {
        runBlocking {
            _uiState.update { InvitationsState.LOADING }
            // Simulate API call
            // Replace with your repository logic
            val token = preferences.getUserInfo()?.token ?: throw IllegalArgumentException("Token not found")
            _invitations.update {
                chimpService.channelService.listInvitations(page, 5, token)
            }
            _uiState.update {InvitationsState.SUCCESS}
        }
    }

    fun acceptInvitation(channelId: Int) {
        //TODO()
    }

    fun declineInvitation(channelId: Int) {
        //TODO()
    }

    fun loadPreviousPage() {
        //loadInvitations(uiState.value.currentPage - 1)
    }

    fun loadNextPage() {
        //loadInvitations(uiState.value.currentPage + 1)
    }


}

enum class InvitationsState {
    LOADING,
    EMPTY,
    SUCCESS,
    ERROR
}
