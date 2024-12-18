package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
class ListInvitationsOutputModel(
    val invitations: List<ChannelInvitationOutputModel>,
    val size: Int,
)
