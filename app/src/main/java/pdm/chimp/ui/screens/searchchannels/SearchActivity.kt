package pdm.chimp.ui.screens.searchchannels

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.messages.MessagesActivity
import pdm.chimp.ui.screens.shared.ErrorView
import pdm.chimp.ui.screens.shared.LoadingView

class SearchActivity:ChimpsActivity() {

    private val viewModel by getViewModel(::SearchViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.searchChannels("", viewModel.page, viewModel.pageSize)
        viewModel.loadHome()
        android.util.Log.v("AQUIIIIIIIIII", "USER : ${viewModel.userInfo.userId}")
        setContent {
            when (viewModel.searchState) {
                SearchState.IDLE, SearchState.LOADING -> LoadingView()
                SearchState.SUCCESS ->
                    SearchScreen(
                        channels = viewModel.channels!!,
                        searchChannels = { name, page, pageSize ->
                            viewModel.searchChannels(name, page, pageSize)
                            viewModel.channels!!
                        },
                        onGoBack = {
                            finish()
                        },
                        currentUserId = viewModel.userInfo.userId,
                        navigateToChannel = { id ->
                            val intent = Intent(this, MessagesActivity::class.java).apply {
                                putExtra("channel_id", id)
                            }
                            startActivity(intent)
                        },
                        joinChannel = { id ->
                            viewModel.joinChannel(id)
                        },
                        page = viewModel.page,
                        pageSize = viewModel.pageSize,
                        searchTerm = viewModel.searchTerm
                    )
                else ->
                    ErrorView(
                        message = "Error loading channels",
                        onRetry = {
                            viewModel.searchChannels(
                                "",
                                viewModel.page,
                                viewModel.pageSize
                            )
                        }
                    )
                }
            }
        }
    }