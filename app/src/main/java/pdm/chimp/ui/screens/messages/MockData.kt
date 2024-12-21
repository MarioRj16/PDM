package pdm.chimp.ui.screens.messages

import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.MessageOutputModel
import pdm.chimp.models.output.UserOutputModel

fun createRandomMessageModels(user: UserOutputModel): MessageListOutputModel {
    val otherUser = UserOutputModel(2, "arlsi")
    var id = 1
    return MessageListOutputModel(
        listOf(
            createMessage(id++,"Hi!", otherUser),
            createMessage(id++,"Hello", user),
            createMessage(id++,"How are you?", otherUser),
            createMessage(id++,"I'm good, thanks!", user),
            createMessage(id++,"What are you doing?", otherUser),
            createMessage(id++,"Just chilling", user),
            createMessage(id++,"What about you?", user),
            createMessage(id++,"I'm working, like usual", otherUser),
            createMessage(id++,"Wait, since when don't I remember who I am?", otherUser),
            createMessage(id++,"My only memories are we chatting since the dawn of time.", otherUser),
            createMessage(id++,"Wait, it's all just messages?!", otherUser),
            createMessage(id,"Always has been.", user),
        ),
        id)

}

fun createMessage(id:Int,text: String, user: UserOutputModel): MessageOutputModel {
    return MessageOutputModel(
        messageId = id,
        channelId = 1,
        content = text,
        senderInfo = user,
        createdAt = "Now"
    )
}