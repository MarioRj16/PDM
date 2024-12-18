package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class MessageOutputModel(
    val messageId: Int,
    val senderInfo: UserOutputModel,
    val channelId: Int,
    val content: String,
    val createdAt: String,
)