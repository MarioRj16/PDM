package pdm.chimp.ui.screens.messages

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.runBlocking
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.channelinfo.ChannelInfoScreen
import pdm.chimp.ui.screens.shared.ErrorView
import pdm.chimp.ui.screens.shared.LoadingView


class MessagesActivity : ChimpsActivity() {

    private val viewModel by getViewModel(::MessagesViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val channelId = intent.getIntExtra("channel_id", -1)

        viewModel.loadHome()
        viewModel.getMessages(channelId)
        viewModel.listen()

        setContent {
            var showChannelInfo by remember { mutableStateOf(false) }

            val messagesState = viewModel.messagesState
            val messages = viewModel.messages
            val channel = viewModel.channel
            val userRole = viewModel.user_role

            when (messagesState) {
                MessagesViewModel.MessagesState.LOADING -> {
                    LoadingView()
                }
                MessagesViewModel.MessagesState.SUCCESS -> {
                    if (channel != null) {
                        if (showChannelInfo) {
                            // Display the ChannelInfoScreen when toggled
                            ChannelInfoScreen(
                                currentUser = viewModel.userInfo,
                                currentUserRole = userRole,
                                channel = channel,
                                members = channel.members,
                                onInviteMember = { username, role ->
                                    viewModel.inviteMember(channel.channelId, username, role)
                                },
                                onLeaveChannel = {
                                    viewModel.leaveChannel(channel.channelId)
                                    finish() // Exit MessagesActivity after leaving the channel
                                },
                                onGoBack = { showChannelInfo = false }
                            )
                        } else {
                            // Main Messages Screen
                            MessagesScreen(
                                messages = messages,
                                onGoBack = { finish() },
                                onSendMessage = { message ->
                                    viewModel.sendMessage(channelId, message)
                                },
                                onGoSettings = { showChannelInfo = true }, // Toggle ChannelInfoScreen
                                user = viewModel.userInfo,
                                userRole = userRole
                            )
                        }
                    } else {
                        ErrorView(message = "Channel not found.", onRetry = {
                            viewModel.getMessages(channelId)
                        })
                    }
                }
                else -> {
                    ErrorView(message = "An error occurred. Please try again.", onRetry = {
                        viewModel.getMessages(channelId)
                    })
                }
            }
        }
    }
}
