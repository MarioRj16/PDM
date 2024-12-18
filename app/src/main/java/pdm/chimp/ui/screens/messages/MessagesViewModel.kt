package pdm.chimp.ui.screens.messages

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class MessagesViewModel(
    private val chimpService:ChimpService,
):ChimpViewModel(chimpService) {
    private var _messagesState by mutableStateOf(MessagesState.IDLE)

    private var _messages: MessageListOutputModel? by mutableStateOf(null)

    fun getMessages():MessageListOutputModel{
        _messagesState = MessagesState.LOADING
        //TODO()
        return _messages!!
    }

    fun getChannel(channelId:Int){//:ChannelOutputModel{
        //TODO()
    }

    //TODO(LISTEN TO ADD TO THE MESSAGES)

    fun sendMessage(message:String){
        //TODO()
    }

    enum class MessagesState {
        IDLE,
        LOADED,
        LOADING,
        SUCCESS
    }
}