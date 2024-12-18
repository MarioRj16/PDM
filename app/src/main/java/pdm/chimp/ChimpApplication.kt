package pdm.chimp

import android.app.Application
/*
class ChimpApplication: Application(), DependenciesContainer {

   // override val sessionManager: SessionManager
/*
    override val chimpService = ChimpService()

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

 */