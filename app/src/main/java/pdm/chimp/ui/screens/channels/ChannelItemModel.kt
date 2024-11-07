package pdm.chimp.ui.screens.channels

import androidx.compose.ui.graphics.painter.Painter


//JUST THE ATRIBUTTES NEEDED FOR DISPLAY
data class ChannelItemModel(
    val id:Int,
    val name: String,
    var lastMessage: MessageModel,
    var unreadMessages: Int,
    //val image: Painter//TODO( could add image to the channel)
)