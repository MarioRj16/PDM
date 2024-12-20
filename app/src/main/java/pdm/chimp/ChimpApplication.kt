package pdm.chimp

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.sse.SSE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.http.utils.ApiConnection
import pdm.chimp.infra.PreferencesDataStore

class ChimpApplication: Application(), DependenciesContainer {
    private val timeout = 15L
    private val chimpDatastore = "chimpDatastore"

    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = chimpDatastore)

    override lateinit var repository: PreferencesRepository

    override fun onCreate() {
        super.onCreate()
        repository = createRepository()
    }

    private fun createRepository(): PreferencesRepository {
        return repositoryDelegate
    }

    private val repositoryDelegate: PreferencesRepository by lazy {
        PreferencesDataStore(applicationContext.dataStore)
    }

    private val client by lazy {
        HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        prettyPrint = true
                        isLenient = true
                    },
                )
            }
            install(SSE)
        }
    }


    override val apiConnection: ApiConnection = ApiConnection(client)

    override val chimpService = ChimpService(apiConnection, repository)
}

