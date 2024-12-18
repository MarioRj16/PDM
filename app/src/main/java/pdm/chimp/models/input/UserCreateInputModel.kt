package pdm.chimp.models.input

data class UserCreateInputModel(
    val username: String,
    val password: String,
    val invitationCode: String,
)
