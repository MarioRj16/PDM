package pdm.chimp.ui.screens.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import pdm.chimp.DependenciesContainer
import pdm.chimp.domain.UserInfo
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.about.AboutActivity
import pdm.chimp.ui.screens.authentication.AuthActivity
import pdm.chimp.ui.screens.channels.ChannelsActivity
import pdm.chimp.ui.screens.invitations.InvitationsActivity
import pdm.chimp.ui.screens.searchchannels.SearchActivity

class HomeActivity: ChimpsActivity(){

    companion object {
        /**
         * Navigates to the [HomeActivity] activity.
         * @param ctx the context to be used.
         * @param userInfo the user information to be passed onto the activity.
         */
        fun navigateTo(ctx: Context, userInfo: UserInfo) {
            ctx.startActivity(createIntent(ctx, userInfo))
        }

        /**
         * Builds the intent used to navigate to the [HomeActivity] activity.
         * @param ctx the context to be used.
         * @param userInfo the user information to be passed onto the activity.
         */
        fun createIntent(ctx: Context, userInfo: UserInfo): Intent {
            val intent = Intent(ctx, HomeActivity::class.java)
            return intent
        }
    }
/*
    private val dependencies by lazy { application as DependenciesContainer }
    private val viewModel by viewModels<HomeViewModel> {
        HomeViewModel.factory(
            dependencies.chimpService,
            dependencies.userInfoRepository,
        )
    }

 */
    private val viewModel by getViewModel(::HomeViewModel)


    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
/*
        lifecycleScope.launch{
            //viewModel.events.collect{}
        }

 */     viewModel.loadHome()
        viewModel.createRegistrationToken() // If you delete this line, the first time you click on "Invite User" you will have no token
        setContent{
            HomeScreen(
                loggedIn = viewModel.isLoggedIn,
                username = viewModel.username,
                onSearchChannelsClick = {
                    val intent = Intent(this, SearchActivity::class.java)
                    startActivity(intent)
                },
                onFetchChannelsClick = {
                    val intent = Intent(this, ChannelsActivity::class.java)
                    startActivity(intent)
                },
                onCreateChannel = { name, isPublic ->
                    viewModel.createChannel(name, isPublic)
                },
                onFetchInvitationsClick = {
                    val intent = Intent(this, InvitationsActivity::class.java)
                    startActivity(intent)
                },
                onInviteUserClick = {
                    viewModel.createRegistrationToken()
                    viewModel.registrationToken
                },
                onAboutClick = {
                    val intent = Intent(this, AboutActivity::class.java)
                    startActivity(intent)
                },
                onLoginClick = {
                    val intent = Intent(this, AuthActivity::class.java)
                    startActivity(intent)
                },
                onLogoutClick = {
                    viewModel.logout()
                },/*
                onRegisterClick = {
                    val intent = Intent(this, AuthActivity::class.java)
                    startActivity(intent)
                },
                */
                loadingState = viewModel.loadingState


            )
        }
    }

}