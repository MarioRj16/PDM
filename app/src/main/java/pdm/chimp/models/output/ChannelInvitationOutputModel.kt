package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class ChannelInvitationOutputModel(
    val channelInvitationId: Int,
    val inviter: UserOutputModel,
    val inviteeId: Int,
    val channel: ChannelOutputModel,
    val role: String,
    val createdAt: String,
)
