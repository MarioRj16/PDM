package pdm.chimp

import android.app.Application
import androidx.datastore.core.DataStore
import okhttp3.OkHttpClient
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.http.utils.ApiConnection
import pdm.chimp.infra.PreferencesDataStore
import java.util.concurrent.TimeUnit.SECONDS

class ChimpApplication: Application(), DependenciesContainer {
    private val timeout = 15L
    private val chimpDatastore = "chimpDatastore"

    private val dataStore: DataStore<Preferences> by preferencesDataStore(chimpDatastore)

    override val userInfoRepository: PreferencesRepository
        get() = PreferencesDataStore(dataStore)

    private val httpClient: OkHttpClient = OkHttpClient.Builder().callTimeout(timeout, SECONDS).build()

    override val apiConnection: ApiConnection = ApiConnection(httpClient)

    override val chimpService = ChimpService(apiConnection)
}

