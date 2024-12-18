package pdm.chimp.ui.screens.channels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class ChannelsViewModel (
    private val chimpService: ChimpService,

):ChimpViewModel(chimpService){

    private var _state: ChannelsState by mutableStateOf(ChannelsState.IDLE)

    val state
        get() = _state


    private var _channels: ChannelListOutputModel? by mutableStateOf(null)

    val channels
        get() = _channels

    enum class ChannelsState{
        IDLE,
        LOADING,
        ERROR,
        SUCCESS
    }
}