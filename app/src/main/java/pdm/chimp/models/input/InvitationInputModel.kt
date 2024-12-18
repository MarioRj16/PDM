package pdm.chimp.models.input

import kotlinx.serialization.Serializable

@Serializable
data class InvitationInputModel(
    val username: String,
    val role: String,
)
