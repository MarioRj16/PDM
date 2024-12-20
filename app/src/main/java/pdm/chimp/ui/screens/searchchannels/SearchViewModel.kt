package pdm.chimp.ui.screens.searchchannels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.DEFAULT_PAGE
import pdm.chimp.DEFAULT_PAGE_SIZE
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.ui.screens.ChimpViewModel
import pdm.chimp.ui.screens.shared.isNotNegative
import pdm.chimp.ui.screens.shared.isPositive

open class SearchViewModel (
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository

):ChimpViewModel(preferences,chimpService) {
    private var _searchState by mutableStateOf(SearchState.IDLE)
    val searchState: SearchState
        get() = _searchState

    private var _channels: ChannelListOutputModel? by mutableStateOf(null)
    val channels: ChannelListOutputModel?
        get() = _channels

    private var _page = MutableStateFlow(DEFAULT_PAGE)
    val page: MutableStateFlow<Int>
        get() = _page

    private var _pageSize = MutableStateFlow(DEFAULT_PAGE_SIZE)
    val pageSize: MutableStateFlow<Int>
        get() = _pageSize


    fun searchChannels(name: String, page: Int, pageSize: Int){
        Log.v("SearchViewModel", "page: $page, pageSize: $pageSize")
        require(page.isPositive()) { "Page must be positive" }
        require(pageSize.isNotNegative()) { "Page size must be positive" }
        viewModelScope.launch {
            _searchState = SearchState.LOADING
            runCatching {
                val token = preferences.getUserInfo()?.token
                    ?: throw IllegalArgumentException("Token not found")
                chimpService.channelService.searchChannels(name, page, pageSize, token)
            }
            .onSuccess { result ->
                _channels = result
                _searchState = SearchState.SUCCESS
            }
            .onFailure { _searchState = SearchState.ERROR }
        }
    }

}