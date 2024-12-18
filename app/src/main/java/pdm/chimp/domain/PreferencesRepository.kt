package pdm.chimp.domain

import pdm.chimp.models.output.LoginOutputModel

interface PreferencesRepository {
    suspend fun getTokenInfo(): LoginOutputModel?

    suspend fun setTokenInfo(tokenInfo: LoginOutputModel)

    suspend fun clearTokenInfo()
}