package pdm.chimp.ui.screens.messages

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class MessagesViewModel(
    private val chimpService:ChimpService,
    private val preferences: PreferencesRepository
):ChimpViewModel(preferences,chimpService) {
    private var _messagesState by mutableStateOf(MessagesState.IDLE)

    private var _messages: MessageListOutputModel? by mutableStateOf(null)

    fun getMessages():MessageListOutputModel{
        _messagesState = MessagesState.LOADING
        //TODO()
        return _messages!!
    }

    fun getChannel(channelId:Int):ChannelOutputModel{
        //TODO()

        return ChannelOutputModel(1,"channel", UserOutputModel(1,""),"2024-12-01",true,
            MembershipListOutputModel(listOf(), 1)
        )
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