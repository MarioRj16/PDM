package pdm.chimp.models.input

import kotlinx.serialization.Serializable

@Serializable
data class ChannelSearchInputModel(
    val channelName: String,
    val isPublic: Boolean,
)
