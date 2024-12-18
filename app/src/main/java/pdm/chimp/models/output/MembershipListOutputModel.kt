package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class MembershipListOutputModel(
    val memberships: List<MembershipOutputModel>,
    val size: Int,
)