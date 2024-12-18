package pdm.chimp.models.input

import kotlinx.serialization.Serializable

@Serializable
data class UserCreateInputModel(
    val username: String,
    val password: String,
    val invitationCode: String,
)
