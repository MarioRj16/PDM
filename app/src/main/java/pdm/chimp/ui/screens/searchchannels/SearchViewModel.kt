package pdm.chimp.ui.screens.searchchannels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class SearchViewModel (
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository

):ChimpViewModel(preferences,chimpService) {

    private var _searchState by mutableStateOf(SearchState.IDLE)

    fun searchChannels(name:String,page:Int,pagesize:Int):ChannelListOutputModel{
        _searchState = SearchState.LOADING
        //TODO()

        return ChannelListOutputModel(listOf(),1,1,1,1,true,true,1,1)
    }

    enum class SearchState {
        IDLE,
        LOADED,
        LOADING,
        SUCCESS
    }
}