package pdm.chimp.ui.screens.messages

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpViewModel
open class MessagesViewModel(
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository
) : ChimpViewModel(preferences, chimpService) {

    private var _messagesState by mutableStateOf(MessagesState.IDLE)
    private var _messages by mutableStateOf(MessageListOutputModel(listOf(), 0))
    private var _channel: ChannelOutputModel? by mutableStateOf(null)
    private var _user_role by mutableStateOf("")

    val messagesState get() = _messagesState
    val messages get() = _messages
    val channel get() = _channel
    val user_role get() = _user_role

    fun listen() {
        viewModelScope.launch {
            chimpService.channelService.listenToAllChannels(
                preferences.getUserInfo()!!.token
            )
        }
    }

    fun getMessages(channelId: Int) {
        _messagesState = MessagesState.LOADING

        viewModelScope.launch {
            runCatching {
                chimpService.channelService.getChannel(channelId, preferences.getUserInfo()!!.token)
            }.onSuccess { result ->
                _channel = result
                findMembership(result)
            }.onFailure {
                _messagesState = MessagesState.ERROR
            }
        }

        viewModelScope.launch {
            runCatching {
                chimpService.channelService.listMessages(channelId, preferences.getUserInfo()!!.token)
            }.onSuccess { result ->
                _messages = result
                _messagesState = MessagesState.SUCCESS
            }.onFailure {
                _messagesState = MessagesState.ERROR
            }
        }
    }

    fun sendMessage(channelId: Int, message: String) {
        viewModelScope.launch {
            runCatching {
                chimpService.channelService.sendMessage(channelId, preferences.getUserInfo()!!.token, message)
            }.onFailure {
                // Log or handle errors here
            }
        }
    }

    private fun findMembership(channel: ChannelOutputModel) {
        viewModelScope.launch {
            channel.members.memberships.forEach {
                if (it.user.userId == userInfo.userId) {
                    _user_role = it.role
                }
            }
        }
    }

    enum class MessagesState {
        IDLE,
        LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }
}
