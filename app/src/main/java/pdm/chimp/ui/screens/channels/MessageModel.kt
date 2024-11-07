package pdm.chimp.ui.screens.channels

data class MessageModel(
    val message: String,
    val author: UserModel,
    val date: String
){
    fun isFromMe(user:UserModel):Boolean= user.id == author.id
}
