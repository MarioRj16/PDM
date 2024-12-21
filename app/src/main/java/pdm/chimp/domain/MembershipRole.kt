package pdm.chimp.domain

enum class MembershipRole(val role: String) {
    OWNER("owner"),
    MEMBER("member"),
    VIEWER("viewer"),
    ;

    companion object {
        fun fromRole(role: String): MembershipRole =
            when (role) {
                "owner" -> OWNER
                "member" -> MEMBER
                "viewer" -> VIEWER
                else -> throw IllegalArgumentException("Invalid role: $role")
            }
    }
}