package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class LoginOutputModel(
    val token: String,
    val expiration: String,
)