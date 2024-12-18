package pdm.chimp.models.output

import kotlinx.serialization.Serializable

@Serializable
data class ChannelCreateOutputModel(
    val channelId: Int
)
