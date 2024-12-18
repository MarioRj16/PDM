package pdm.chimp.ui.screens.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.about.AboutActivity
import pdm.chimp.ui.screens.authentication.login.LoginActivity
import pdm.chimp.ui.screens.authentication.register.RegisterActivity
import pdm.chimp.ui.screens.invitations.InvitationsActivity
import pdm.chimp.ui.screens.searchchannels.SearchActivity

class HomeActivity: ChimpsActivity(){

    private val viewModel by getViewModel(::HomeViewModel)

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
/*
        lifecycleScope.launch{
            //viewModel.events.collect{}
        }

 */
        setContent{
            HomeScreen(
                loggedIn = viewModel.isLoggedIn,
                username = viewModel.username,
                onSearchChannelsClick = {
                    val intent = Intent(this, SearchActivity::class.java)
                    startActivity(intent)
                },
                onFetchChannelsClick = {
                    val intent = Intent(this, SearchActivity::class.java)
                    startActivity(intent)
                },
                onCreateChannel = { name, isPublic ->

                    //TODO()
                },
                onFetchInvitationsClick = {
                    val intent = Intent(this, InvitationsActivity::class.java)
                    startActivity(intent)
                },
                onInviteUserClick = {
                    //TODO()
                     ""
                },
                onAboutClick = {
                    val intent = Intent(this, AboutActivity::class.java)
                    startActivity(intent)
                },
                onLoginClick = {
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                },
                onLogoutClick = {
                    //TODO(LOGOUT)
                    //RELOAD HOME MAYBE
                },
                onRegisterClick = {
                    val intent = Intent(this, RegisterActivity::class.java)
                    startActivity(intent)
                },
                loadingState = viewModel.loadingState


            )
        }
    }

}