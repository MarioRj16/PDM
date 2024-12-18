package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class ChannelOutputModel(
    val channelId: Int,
    val channelName: String,
    val owner: UserOutputModel,
    val createdAt: String,
    val isPublic: Boolean,
    val members: MembershipListOutputModel,
)
