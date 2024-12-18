package pdm.chimp.models.output

class ListInvitationsOutputModel(
    val invitations: List<ChannelInvitationOutputModel>,
    val size: Int,
)
