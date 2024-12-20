package pdm.chimp.domain

import pdm.chimp.models.output.LoginOutputModel
import pdm.chimp.models.output.MessageOutputModel

interface PreferencesRepository {
    suspend fun getUserInfo(): UserInfo?

    suspend fun setUserInfo(userInfo: UserInfo)

    suspend fun clearUserInfo()

    suspend fun getMessages(): List<MessageInfo>

    suspend fun addMessage(message: MessageInfo)

    suspend fun clearMessages()
}