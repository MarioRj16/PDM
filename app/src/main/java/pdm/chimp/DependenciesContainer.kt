package pdm.chimp

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import okhttp3.OkHttpClient
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.http.utils.ApiConnection
import pdm.chimp.infra.PreferencesDataStore

interface DependenciesContainer {

    val chimpService: ChimpService
    val apiConnection: ApiConnection
    val userInfoRepository: PreferencesRepository

}