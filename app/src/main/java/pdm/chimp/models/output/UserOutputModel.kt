package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class UserOutputModel(
    val userId: Int,
    val username: String,
)
