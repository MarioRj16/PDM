package pdm.chimp.ui.screens.invitations

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.DEFAULT_PAGE
import pdm.chimp.DEFAULT_PAGE_SIZE_INVITATIONS
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class InvitationsViewModel (
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository
): ChimpViewModel(preferences,chimpService) {
    private var _uiState: InvitationState by mutableStateOf(InvitationState.LOADING)
    val uiState: InvitationState
        get() = _uiState

    private var _invitations: InvitationsListOutputModel? by mutableStateOf(null)
    val invitations: InvitationsListOutputModel?
        get() = _invitations

    private val _page = MutableStateFlow(DEFAULT_PAGE)
    val page: Int
        get() = _page.value

    fun loadInvitations() {
        viewModelScope.launch {
            _uiState = InvitationState.LOADING
            runCatching {
                val token = preferences.getUserInfo()?.token ?: throw IllegalArgumentException("Token not found")
                chimpService.channelService.listInvitations(page, DEFAULT_PAGE_SIZE_INVITATIONS, token)
            }
            .onSuccess { result ->
                _invitations = result
                _uiState = InvitationState.SUCCESS
            }
            .onFailure { _uiState = InvitationState.ERROR }
        }
    }

    fun acceptInvitation(channelId: Int) {
        viewModelScope.launch {
            _uiState = InvitationState.LOADING
            runCatching {
                val token = preferences.getUserInfo()?.token
                    ?: throw IllegalArgumentException("Token not found")
                chimpService.channelService.acceptInvitation(channelId, token)
            }
            .onSuccess {
                loadInvitations()
                _uiState = InvitationState.SUCCESS
            }
            .onFailure { _uiState = InvitationState.ERROR }
        }
    }

    fun declineInvitation(channelId: Int) {
        viewModelScope.launch {
            _uiState = InvitationState.LOADING
            runCatching {
                val token = preferences.getUserInfo()?.token
                    ?: throw IllegalArgumentException("Token not found")
                chimpService.channelService.declineInvitation(channelId, token)
            }
            .onSuccess {
                loadInvitations()
                _uiState = InvitationState.SUCCESS
            }
            .onFailure { _uiState = InvitationState.ERROR }
         }
    }

    fun loadPreviousPage() {
        if (_page.value > DEFAULT_PAGE) {
            _page.compareAndSet(_page.value, _page.value - 1)
            loadInvitations()
        }
    }

    fun loadNextPage() {
        _page.compareAndSet(_page.value, _page.value + 1)
        loadInvitations()
    }
}
