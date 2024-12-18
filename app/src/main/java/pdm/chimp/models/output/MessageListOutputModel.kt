package pdm.chimp.models.output

data class MessageListOutputModel(
    val messages: List<MessageOutputModel>,
    val total: Int,
)
