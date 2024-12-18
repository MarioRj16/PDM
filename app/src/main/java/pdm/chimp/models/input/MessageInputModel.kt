package pdm.chimp.models.input

import kotlinx.serialization.Serializable

@Serializable
data class MessageInputModel(
    val content: String
)
