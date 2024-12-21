package pdm.chimp.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.MessageOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.home.HomeViewModel.HomeState


open class ChimpViewModel(
    private val preferences: PreferencesRepository,
    private val chimpService: ChimpService
) : ViewModel() {

    private var listeningJob: Job? = null

    // A shared flow for broadcasting incoming messages
    private val _incomingMessages = MutableSharedFlow<MessageOutputModel>()
    val incomingMessages = _incomingMessages.asSharedFlow()

    private var _state: HomeState by mutableStateOf(HomeState.IDLE)
    var _isLoggedIn: Boolean by mutableStateOf(false)
    var _username: String by mutableStateOf("")
    var _userId: Int by mutableStateOf(0)

    val state get() = _state
    val isLoggedIn get() = _isLoggedIn
    val username get() = _username
    val userId get() = _userId
    val userInfo get() = UserOutputModel(userId, username)

    fun listen() {
        if (listeningJob?.isActive == true) {
            Log.d("ChimpViewModel", "Already listening to channels.")
            return
        }

        listeningJob = viewModelScope.launch {
            chimpService.channelService.listenToAllChannels(
                token = preferences.getUserInfo()!!.token
            ) { messageEvent ->
                viewModelScope.launch {
                    // Broadcast the received message
                    Log.d("ChimpViewModel", "New message received: ${messageEvent.content}")
                    _incomingMessages.emit(messageEvent)
                }
            }
        }
    }

    fun loadHome() {
        _state = HomeState.LOADING_HOME
        viewModelScope.launch {
            runBlocking {
                if (preferences.getUserInfo() == null) {
                    _state = HomeState.HOME_LOADED
                    return@runBlocking
                }
                preferences.getUserInfo()?.let {
                    _isLoggedIn = true
                    _state = HomeState.LOADING_USER_HOME
                    try {
                        val userInfo =
                            chimpService.userService.home(preferences.getUserInfo()?.token!!)
                        _username = userInfo.username
                        _userId = userInfo.userId

                        // Start listening to all channels after login
                        listen()
                    } catch (e: Exception) {
                        Log.e("ChimpViewModel", e.toString())
                        _isLoggedIn = false
                        _state = HomeState.HOME_LOADED
                        preferences.clearUserInfo()
                        return@runBlocking
                    }
                }
                _state = HomeState.HOME_LOADED
            }
        }
    }
}
