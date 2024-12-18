package pdm.chimp.models.output

data class ChannelInvitationOutputModel(
    val channelInvitationId: Int,
    val inviter: UserOutputModel,
    val inviteeId: Int,
    val channel: ChannelOutputModel,
    val role: String,
    val createdAt: String,
)
