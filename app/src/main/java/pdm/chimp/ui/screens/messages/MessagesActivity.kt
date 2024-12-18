package pdm.chimp.ui.screens.messages

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.channelinfo.ChannelInfoActivity

class MessagesActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::MessagesViewModel)

    @SuppressLint("StateFlowValueCalledInComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val channelId = intent.getIntExtra("channel_id", -1)
        val channel = viewModel.getChannel(channelId)
        setContent{
            MessagesScreen(
                messages = viewModel.getMessages(),
                onGoBack = {
                    finish()
                },
                onSendMessage = { message ->
                    viewModel.sendMessage(message)
                },
                onGoSettings = {
                    val intent = Intent(this, ChannelInfoActivity::class.java).apply {
                        putExtra("channel", channel)

                    }
                    startActivity(intent)
                },
                user = viewModel.userInfo.value!!,
                channel = viewModel.getChannel(channelId)
            )
        }
    }
}