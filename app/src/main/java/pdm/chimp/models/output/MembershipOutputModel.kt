package pdm.chimp.models.output

import android.os.Parcelable
import kotlinx.serialization.Serializable
import kotlinx.parcelize.Parcelize


@Serializable
@Parcelize
data class MembershipOutputModel(
    val membershipId: Int,
    val user: UserOutputModel,
    val channelId: Int,
    val role: String,
    val joinedAt: String,
): Parcelable