package pdm.chimp.infra

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.LoginOutputModel
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import pdm.chimp.domain.MessageInfo
import pdm.chimp.domain.UserInfo

class PreferencesDataStore(
    private val dataStore: DataStore<Preferences>
): PreferencesRepository {
    companion object {
        private const val TOKEN_KEY = "token"
        private const val TOKEN_EXPIRATION_KEY = "token_expiration"
        private const val MESSAGES_KEY = "messages"
    }

    private val tokenKey = stringPreferencesKey(TOKEN_KEY)
    private val tokenExpirationKey = stringPreferencesKey(TOKEN_EXPIRATION_KEY)
    private val messagesKey = stringPreferencesKey(MESSAGES_KEY)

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


    override suspend fun getMessages(): List<MessageInfo> {
        val preferences = dataStore.data.first()
        val messagesJson = preferences[messagesKey]
        return if (messagesJson != null) {
            Json.decodeFromString(messagesJson)
        } else {
            emptyList()
        }
    }

    override suspend fun addMessage(message: MessageInfo) {
        val preferences = dataStore.data.first()
        val messagesJson = preferences[messagesKey]
        val messages = if (messagesJson != null) {
            Json.decodeFromString<MutableList<MessageInfo>>(messagesJson)
        } else {
            mutableListOf()
        }
        messages.add(message)
        dataStore.edit { preferences ->
            preferences[messagesKey] = Json.encodeToString(messages)
        }
    }

    override suspend fun clearMessages() {
        dataStore.edit { preferences ->
            preferences.remove(messagesKey)
        }
    }

}