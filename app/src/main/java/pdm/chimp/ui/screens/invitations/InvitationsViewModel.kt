package pdm.chimp.ui.screens.invitations

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelInvitationOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.models.output.ListInvitationsOutputModel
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
    val invitations get() = _invitations.value
    init {
        loadInvitations()
    }

    fun loadInvitations(page: Int = 1) {
        _uiState.update { InvitationsState.LOADING }
        // Simulate API call
        // Replace with your repository logic
        val mockInvitations = listOf(
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
            ChannelInvitationOutputModel(1, UserOutputModel(1,"inviter"),1, ChannelOutputModel(1,"channel", UserOutputModel(1,"invitee"), "2024-12-01",true,
                MembershipListOutputModel(listOf(MembershipOutputModel(1, UserOutputModel(1,"invitee"), 1, "Member","2024-12-01")), 1)
            ),
                "Member", "2024-12-01"),
        )

        val mockInvitationsOutputModel=InvitationsListOutputModel(
            mockInvitations,
            mockInvitations.size,
            0,
            0,
            0,
            false,
            false,
            null,
            null,
            )
        _invitations.update { mockInvitationsOutputModel }
        _uiState.update {InvitationsState.SUCCESS}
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

    enum class InvitationsState {
        LOADING,
        EMPTY,
        SUCCESS
    }

}
