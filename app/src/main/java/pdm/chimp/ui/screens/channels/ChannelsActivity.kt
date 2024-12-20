package pdm.chimp.ui.screens.channels

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.messages.MessagesActivity
import pdm.chimp.ui.screens.shared.ErrorView
import pdm.chimp.ui.screens.shared.IdleView
import pdm.chimp.ui.screens.shared.LoadingView

class ChannelsActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::ChannelsViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Trigger channel loading
        viewModel.loadHome()
        viewModel.loadChannels()
        setContent {
            // Observe the state and channels
            val state = viewModel.stateChannels
            val channels = viewModel.channels

            when (state) {
                ChannelsViewModel.ChannelsState.LOADING -> {
                    LoadingView()
                }
                ChannelsViewModel.ChannelsState.SUCCESS -> {
                    if (channels != null) {
                        ChannelsScreen(
                            channels = channels,
                            onGoBack = { finish() },
                            onGoToChannel = { id ->
                                android.util.Log.d("CHANNELS", "GO TO CHANNEL $id")
                                val intent = Intent(this, MessagesActivity::class.java).apply {
                                    putExtra("channel_id", id)
                                }
                                startActivity(intent)
                            }
                        )
                    }
                }
                ChannelsViewModel.ChannelsState.ERROR -> {
                    ErrorView(
                        message = "Failed to load channels.",
                        onRetry = { viewModel.loadChannels() }
                    )
                }
                else -> {
                    IdleView() // Show an idle state view if needed
                }
            }
        }
    }


}