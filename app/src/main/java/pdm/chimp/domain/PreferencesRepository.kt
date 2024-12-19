package pdm.chimp.domain

import pdm.chimp.models.output.LoginOutputModel

interface PreferencesRepository {
    suspend fun getUserInfo(): UserInfo?

    suspend fun setUserInfo(userInfo: UserInfo)

    suspend fun clearUserInfo()
}