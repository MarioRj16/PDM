package pdm.chimp.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.home.HomeViewModel.HomeState


sealed interface ViewModelOperationState {
    data object Idle : ViewModelOperationState
    data class Loading(val job: Job) : ViewModelOperationState
    data class Error(val exception: Throwable, val canRetry: Boolean = false) :
        ViewModelOperationState
}


open class ChimpViewModel(
    private val preferences: PreferencesRepository,
    private val chimpService: ChimpService
): ViewModel() {

    private var _state: HomeState by mutableStateOf(HomeState.IDLE)

    var _isLoggedIn: Boolean by mutableStateOf(false)
    var _username: String by mutableStateOf("")
    var _userId: Int by mutableStateOf(0)

    fun loadSseEmitter(): Job {
        return CoroutineScope(Dispatchers.IO).launch {
            if (preferences.getUserInfo()?.token != null) {
                chimpService.channelService.listenToAllChannels(
                    preferences.getUserInfo()!!.token, preferences
                )
            }
        }
    }




    val state
        get() = _state

    val isLoggedIn
        get() = _isLoggedIn

    val username
        get() = _username

    val userInfo
        get() = UserOutputModel(_userId, username)


    fun listen() {
        CoroutineScope(Dispatchers.IO).launch {
            println("Listening to all channels2223")
            if(preferences.getUserInfo()?.token != null){
                chimpService.channelService.listenToAllChannels(
                    preferences.getUserInfo()!!.token,
                    preferences
                )
            }
        }
    }


    fun loadHome(){
        _state = HomeState.LOADING_HOME
        viewModelScope.launch {
            if(preferences.getUserInfo() == null){
                _state = HomeState.HOME_LOADED
                return@launch
            }
            preferences.getUserInfo()?.let {

                _isLoggedIn = true
                _state = HomeState.LOADING_USER_HOME
                try {
                    val userInfo = chimpService.userService.home(preferences.getUserInfo()?.token!!)
                    _username = userInfo.username
                    _userId = userInfo.userId
                }catch (e: Exception){
                    Log.e("ChimpViewModel", e.toString())
                    _isLoggedIn = false
                    _state = HomeState.HOME_LOADED
                    preferences.clearUserInfo()
                    return@launch
                }

            }

            _state = HomeState.HOME_LOADED
        }

    }
/*
    private fun confirmExpirationDate(){
        viewModelScope.launch {
            val userInfo = preferences.getUserInfo()
            if(userInfo != null){
                val expirationDate = chimpService.userService.confirmExpirationDate(userInfo.token!!)
                if(expirationDate != null){
                    preferences.clearUserInfo()
                    _isLoggedIn = false
                }
            }
        }
    }

 */
    /*
    private var retryFunction: (suspend CoroutineScope.() -> Unit)? = null

    var viewOperationState by mutableStateOf<ViewModelOperationState>(ViewModelOperationState.Idle)

    protected val viewModelTag: String = this.javaClass.simpleName


    protected fun viewModelAction(
        canRetry: Boolean = false,
        function: suspend CoroutineScope.() -> Unit,
    ) {
        viewModelScope.launch {
            viewOperationState = ViewModelOperationState.Loading(coroutineContext.job)
            safeCallInternal(this, canRetry, function)
            if (viewOperationState !is ViewModelOperationState.Error)
                viewOperationState = ViewModelOperationState.Idle
        }
    }

    protected fun viewModelActionWithRetry(function: suspend CoroutineScope.() -> Unit) {
        viewModelAction(true, function)
    }


    private suspend fun safeCallInternal(
        cs: CoroutineScope,
        canRetry: Boolean = false,
        function: suspend CoroutineScope.() -> Unit,
    ) {
        try {
            function(cs)
        } catch (e: Exception) {

            if (canRetry)
                retryFunction = function

            viewOperationState = ViewModelOperationState.Error(e, canRetry)
            Log.e(viewModelTag, e.toString(), e)
        }
    }


    fun errorDismiss() {
        viewOperationState = ViewModelOperationState.Idle
    }

    fun errorRetry() {
        val retry = retryFunction;

        retryFunction = null;
        viewOperationState = ViewModelOperationState.Idle

        if (retry != null)
            viewModelActionWithRetry(function = retry)
    }

     */
}