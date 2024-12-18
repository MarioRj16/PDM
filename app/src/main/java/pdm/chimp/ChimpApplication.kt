package pdm.chimp

import android.app.Application
import androidx.datastore.core.DataStore
import okhttp3.OkHttpClient
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.infra.PreferencesDataStore

class ChimpApplication: Application(), DependenciesContainer {

    private val chimpDatastore = "chimpDatastore"

    private val dataStore: DataStore<Preferences> by preferencesDataStore(chimpDatastore)

    private val tokenInfoRepository: PreferencesRepository
        get() = PreferencesDataStore(dataStore)

    val httpClient: OkHttpClient =
        OkHttpClient.Builder()
            .build()

    override val chimpService = ChimpService(httpClient)

}

