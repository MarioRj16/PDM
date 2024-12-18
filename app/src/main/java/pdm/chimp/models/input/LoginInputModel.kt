package pdm.chimp.models.input

import kotlinx.serialization.Serializable

@Serializable
data class LoginInputModel(
    val username: String,
    val password: String,
)
