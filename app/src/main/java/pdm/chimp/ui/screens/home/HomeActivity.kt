package pdm.chimp.ui.screens.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import pdm.chimp.ui.screens.about.AboutActivity

//TODO(Change activity for a general type with api connected)
class HomeActivity: ComponentActivity(){
/*
    private val viewModel by getViewModel(::HomeViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            viewModel.events.collect {
                handleEvent(it)
            }
        }

        if (viewModel.state == HomeViewModel.HomeState.IDLE) {
            viewModel.updateHomeLinks()
            viewModel.loadHome()
        }

        setContent {
            HomeScreen(
                loggedIn = viewModel.isLoggedIn,
                username = viewModel.username,
                onSearchChannelsClick = { viewModel.navigateTo<SearchChannelsActivity>() },
                onFetchChannelsClick = { viewModel.navigateTo<ChannelsActivity>() },
                onFetchInvitationsClick = { viewModel.navigateTo<InvitationsActivity>() },
                onLoginClick = { viewModel.navigateTo<LoginActivity>() },
                onRegisterClick = { viewModel.navigateTo<RegisterActivity>() },
                onLogoutClick = { viewModel.logout() },
                onAboutClick = { viewModel.navigateTo<AboutActivity>() },
                loadingState = viewModel.loadingState
            )
        }
    }

    private suspend fun handleEvent(event: Event) {
        when (event) {
            is HomeEvent.Navigate -> {
                val links = viewModel.getLinks()

                when (event.clazz) {
                    LoginActivity::class.java, RegisterActivity::class.java ->
                        navigateWithLinksToForResult(
                            activityResultLauncher = userHomeForResult,
                            clazz = event.clazz,
                            links = links
                        )
                    else -> navigateWithLinksTo(clazz = event.clazz, links = links)
                }

                viewModel.setLoadingStateToLoaded()
            }
            is Event.Error -> showToast(event.message, ToastDuration.LONG)
        }
    }

 */
}