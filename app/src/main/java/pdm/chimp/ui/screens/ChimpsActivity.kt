package pdm.chimp.ui.screens

import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import pdm.chimp.ChimpService
import pdm.chimp.DependenciesContainer

open class ChimpsActivity: ComponentActivity() {

    protected val dependenciesContainer by lazy{
        (application as DependenciesContainer)
    }



    protected inline fun <reified T : ChimpViewModel> getViewModel(
        crossinline constructor: (
            chimpService: ChimpService,
           // sessionManager: SessionManager
        ) -> T
    ) = viewModelInit {
        constructor(
            dependenciesContainer.chimpService,
          //  dependenciesContainer.sessionManager
        )
    }

}

@Suppress("UNCHECKED_CAST")
inline fun <reified T : ViewModel> ComponentActivity.viewModelInit(crossinline block: () -> T) =
    viewModels<T> {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T = block() as T
        }
    }