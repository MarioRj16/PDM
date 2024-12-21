package pdm.chimp.ui.screens.messages

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import kotlinx.coroutines.runBlocking
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.channelinfo.ChannelInfoActivity
import pdm.chimp.ui.screens.shared.ErrorView
import pdm.chimp.ui.screens.shared.LoadingView


class MessagesActivity : ChimpsActivity() {

    private val viewModel by getViewModel(::MessagesViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val channelId = intent.getIntExtra("channel_id", -1)

        // Load messages and channel data
        viewModel.loadHome()
        viewModel.getMessages(channelId)
        //viewModel.listen()

        setContent {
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
                        MessagesScreen(
                            messages = messages,
                            onGoBack = { finish() },
                            onSendMessage = { message ->
                                viewModel.sendMessage(channelId, message)
                            },
                            onGoSettings = {
                                val intent = Intent(this, ChannelInfoActivity::class.java).apply {
                                    putExtra("channel", channel)
                                    putExtra("current_user", userRole)
                                }
                                startActivity(intent)
                            },
                            user = viewModel.userInfo,
                            userRole = userRole
                        )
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
