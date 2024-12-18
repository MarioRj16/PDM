package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class MessageListOutputModel(
    val messages: List<MessageOutputModel>,
    val total: Int,
)
