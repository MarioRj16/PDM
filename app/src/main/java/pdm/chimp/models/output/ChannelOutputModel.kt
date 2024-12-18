package pdm.chimp.models.output

import android.os.Parcelable
import kotlinx.serialization.Serializable
import kotlinx.parcelize.Parcelize

@Serializable
@Parcelize
data class ChannelOutputModel(
    val channelId: Int,
    val channelName: String,
    val owner: UserOutputModel,
    val createdAt: String,
    val isPublic: Boolean,
    val members: MembershipListOutputModel,
):Parcelable
