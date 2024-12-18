package pdm.chimp.ui.screens.channelinfo

import android.os.Bundle
import androidx.activity.compose.setContent
import pdm.chimp.ChimpService
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MembershipOutputModel
import pdm.chimp.ui.screens.ChimpsActivity

class ChannelInfoActivity():ChimpsActivity() {

    private val viewModel by getViewModel (::ChannelInfoViewModel)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val currentUser = intent.getParcelableExtra<MembershipOutputModel>("current_user")!!
        val channel = intent.getParcelableExtra<ChannelOutputModel>("channel")!!
        val members = intent.getParcelableExtra<MembershipListOutputModel>("members")!!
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
                    viewModel.inviteMember(username,role)
                },
                onLeaveChannel = {
                    viewModel.leaveChannel()
                },
                currentUser = currentUser,
                channel = channel,
                members = members,

            )

        }
    }
}