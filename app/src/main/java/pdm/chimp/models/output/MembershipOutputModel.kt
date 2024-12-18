package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class MembershipOutputModel(
    val membershipId: Int,
    val user: UserOutputModel,
    val channelId: Int,
    val role: String,
    val joinedAt: String,
)