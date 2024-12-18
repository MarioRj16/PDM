package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
class InvitationsListOutputModel(
    val invitations: List<ChannelInvitationOutputModel>,
    val pageSize: Int,
    val page: Int,
    val totalPages: Int,
    val totalSize: Int,
    val hasPrevious: Boolean,
    val hasNext: Boolean,
    val previousPage: Int?,
    val nextPage: Int?,
)