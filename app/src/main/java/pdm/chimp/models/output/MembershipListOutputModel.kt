package pdm.chimp.models.output

data class MembershipListOutputModel(
    val memberships: List<MembershipOutputModel>,
    val size: Int,
)