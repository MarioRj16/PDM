package pdm.chimp.infra

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.LoginOutputModel
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import pdm.chimp.domain.UserInfo

class PreferencesDataStore(
    private val dataStore: DataStore<Preferences>
): PreferencesRepository {
    companion object {
        private const val TOKEN_KEY = "token"
        private const val TOKEN_EXPIRATION_KEY = "token_expiration"
    }

    private val tokenKey = stringPreferencesKey(TOKEN_KEY)
    private val tokenExpirationKey = stringPreferencesKey(TOKEN_EXPIRATION_KEY)

    override suspend fun getUserInfo(): UserInfo? {
        val preferences = dataStore.data.first()
        val token = preferences[tokenKey]
        val tokenExpiration = preferences[tokenExpirationKey]
        if (token != null && tokenExpiration != null) {
            return LoginOutputModel(token, tokenExpiration)
        }
        return null
    }

    override suspend fun setUserInfo(userInfo: UserInfo) {
        dataStore.edit { preferences ->
            preferences[tokenKey] = userInfo.token
            preferences[tokenExpirationKey] = userInfo.expiration
        }
    }

    override suspend fun clearUserInfo() {
        dataStore.edit { preferences ->
            preferences.remove(tokenKey)
            preferences.remove(tokenExpirationKey)
            preferences.clear()
        }
    }

}