package pdm.chimp.ui.screens.searchchannels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import pdm.chimp.ChimpService
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.ui.screens.ChimpViewModel

open class SearchViewModel (
    private val chimpService: ChimpService,

):ChimpViewModel(chimpService) {
    //TODO()

    private var _searchState by mutableStateOf(SearchState.IDLE)


    fun searchChannels(name:String,page:Int,pagesize:Int):ChannelListOutputModel{
        _searchState = SearchState.LOADING
        //TODO()
    }

    enum class SearchState {
        IDLE,
        LOADED,
        LOADING,
        SUCCESS
    }
}