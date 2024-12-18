package pdm.chimp.ui.screens.searchchannels

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.messages.MessagesActivity

class SearchActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::SearchViewModel)

    @SuppressLint("StateFlowValueCalledInComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            SearchScreen(
                channels = viewModel.searchChannels("",1,10),
                searchChannels= { name,page,pagesize ->
                    viewModel.searchChannels(name,page,pagesize)
                },
                onGoBack = {
                    finish()
                },
                currentUserId = viewModel.userInfo.value!!.userId,
                navigateToChannel = { id ->
                    val intent = Intent(this, MessagesActivity::class.java).apply {
                        putExtra("channel_id", id)
                    }
                    startActivity(intent)
                },
                joinChannel = {

                }
            )
        }
    }

}