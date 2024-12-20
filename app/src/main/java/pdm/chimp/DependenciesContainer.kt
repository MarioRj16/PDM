package pdm.chimp

import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.http.utils.ApiConnection

interface DependenciesContainer {

    val chimpService: ChimpService
    val apiConnection: ApiConnection
    val repository: PreferencesRepository

}