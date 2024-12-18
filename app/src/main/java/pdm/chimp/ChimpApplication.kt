package pdm.chimp

import android.app.Application
import okhttp3.OkHttpClient

class ChimpApplication: Application(), DependenciesContainer {

    val httpClient: OkHttpClient =
        OkHttpClient.Builder()
            .build()

    override val chimpService = ChimpService(httpClient)
/*
    override val sessionManager: SessionManager
        get() = TODO("Not yet implemented")


 */
    override fun onCreate() {
        super.onCreate()



        //sessionManager = SessionManager(this)
    }
    companion object{
        const val TAG = "ChimpApplication"
    }
}

