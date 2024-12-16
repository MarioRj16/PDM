package pdm.chimp.ui.screens.invitations

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class InvitationsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(InvitationsUiState())
    val uiState: StateFlow<InvitationsUiState> = _uiState

    init {
        loadInvitations()
    }

    fun loadInvitations(page: Int = 1) {
        _uiState.update { it.copy(isLoading = true) }
        // Simulate API call
        // Replace with your repository logic
        val mockInvitations = listOf(
            ChannelInvitation(1, "Channel 1", "Admin", "User1", "2024-12-01"),
            ChannelInvitation(2, "Channel 2", "Member", "User2", "2024-12-02"),
            ChannelInvitation(3, "Channel 3", "Admin", "User3", "2024-12-03"),
            ChannelInvitation(4, "Channel 4", "Member", "User4", "2024-12-04"),
            ChannelInvitation(5, "Channel 5", "Admin", "User5", "2024-12-05"),
            ChannelInvitation(6, "Channel 6", "Member", "User6", "2024-12-06"),
            ChannelInvitation(7, "Channel 7", "Admin", "User7", "2024-12-07"),
            ChannelInvitation(8, "Channel 8", "Member", "User8", "2024-12-08"),
            ChannelInvitation(9, "Channel 9", "Admin", "User9", "2024-12-09"),
            ChannelInvitation(10, "Channel 10", "Member", "User10", "2024-12-10")
        )
        _uiState.update {
            it.copy(
                isLoading = false,
                invitations = mockInvitations,
                hasPrevious = true,
                hasNext = true,
                currentPage = page
            )
        }
    }

    fun acceptInvitation(channelId: Int) {
        // Handle accept logic
        _uiState.update {
            it.copy(invitations = it.invitations.filter { invite -> invite.channelId != channelId })
        }
    }

    fun declineInvitation(channelId: Int) {
        // Handle decline logic
        _uiState.update {
            it.copy(invitations = it.invitations.filter { invite -> invite.channelId != channelId })
        }
    }

    fun loadPreviousPage() {
        loadInvitations(uiState.value.currentPage - 1)
    }

    fun loadNextPage() {
        loadInvitations(uiState.value.currentPage + 1)
    }
}

data class InvitationsUiState(
    val isLoading: Boolean = false,
    val invitations: List<ChannelInvitation> = emptyList(),
    val hasPrevious: Boolean = false,
    val hasNext: Boolean = false,
    val currentPage: Int = 1
)

data class ChannelInvitation(
    val channelId: Int,
    val channelName: String,
    val role: String,
    val inviterName: String,
    val invitedDate: String
)
