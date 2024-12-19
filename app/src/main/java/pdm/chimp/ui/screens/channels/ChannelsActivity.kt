package pdm.chimp.ui.screens.channels

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.messages.MessagesActivity

class ChannelsActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::ChannelsViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        viewModel.loadChannels()
        setContent{
            ChannelsScreen(
                channels = viewModel.channels!!,
                onGoBack = {
                    finish()
                },
                onGoToChannel = { id ->
                    val intent = Intent(this, MessagesActivity::class.java).apply {
                        putExtra("channel_id", id)
                    }
                    startActivity(intent)
                }
            )
        }
    }

}