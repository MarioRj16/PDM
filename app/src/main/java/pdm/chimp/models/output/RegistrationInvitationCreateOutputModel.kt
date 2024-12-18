package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class RegistrationInvitationCreateOutputModel(
    val invitationCode: String
)
