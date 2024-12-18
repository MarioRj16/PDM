package pdm.chimp.ui.screens.channelinfo

import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ChimpService
import pdm.chimp.ui.screens.ChimpsActivity

class ChannelInfoActivity():ChimpsActivity() {

    private val viewModel by getViewModel (::ChannelInfoViewModel)



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val channelId = intent.getIntExtra("channel_id", -1)
        val channelName = intent.getStringExtra("channel_name")
        val channelOwner = intent.getStringExtra("channel_owner")
        val userRole = intent.getStringExtra("user_role")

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
        //TODO(get away to get full objects with this)
        setContent{
            ChannelInfoScreen(
                onGoBack = {
                    finish()
                },
                onInviteMember = { username, role ->
                    viewModel.inviteMember(username,role)
                },
                onLeaveChannel = {
                    viewModel.leaveChannel()
                },

                currentUser = viewModel.currentUser,
                channel = viewModel.channel,
                members = viewModel.members,

            )

        }
    }
}