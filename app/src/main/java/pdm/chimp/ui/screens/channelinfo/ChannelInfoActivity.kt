package pdm.chimp.ui.screens.channelinfo

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ChimpService
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MembershipOutputModel
import pdm.chimp.ui.screens.ChimpsActivity
import pdm.chimp.ui.screens.channels.ChannelsActivity
import pdm.chimp.ui.screens.home.HomeActivity

class ChannelInfoActivity():ChimpsActivity() {

    private val viewModel by getViewModel (::ChannelInfoViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel.loadHome()
        val currentUser = intent.getStringExtra("current_user")!!
        val channel = intent.getParcelableExtra<ChannelOutputModel>("channel")!!
        /*
        import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Channel(
    val id: Int,
    val name: String,
    val owner: User,
    val members: List<User>
) : Parcelable


val intent = Intent(context, ChannelInfoActivity::class.java).apply {
    putExtra("channel", channel)
}
context.startActivity(intent)



val channel = intent.getParcelableExtra<Channel>("channel")
viewModel.loadChannelData(channel)

         */

        //MembershipOutputModel
        //ChannelOutputModel
        //MembershipListOutputModel


        //TODO(get away to get full objects with this)
        setContent{
            ChannelInfoScreen(
                onGoBack = {
                    finish()
                },
                onInviteMember = { username, role ->
                    viewModel.inviteMember(channel.channelId,username,role)
                },
                onLeaveChannel = {
                    viewModel.leaveChannel(channel.channelId)
                    //val intent= Intent(this,HomeActivity::class.java)
                   // startActivity(intent)
                    finish()
                },
                currentUser =viewModel.userInfo,
                currentUserRole = currentUser,
                channel = channel,
                members = channel.members,

            )

        }
    }
}