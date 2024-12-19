package pdm.chimp.ui.screens.authentication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pdm.chimp.ChimpService
import pdm.chimp.domain.AuthState
import pdm.chimp.domain.IOState
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.domain.UserInfo
import pdm.chimp.domain.getOrNull
import pdm.chimp.domain.loadSuccess
import pdm.chimp.domain.loading
import pdm.chimp.domain.saved
import pdm.chimp.domain.saving
import pdm.chimp.ui.screens.ChimpViewModel

open class AuthenticationViewModel(
    private val chimpService: ChimpService,
    private val preferences: PreferencesRepository,
): ChimpViewModel(preferences,chimpService) {

    companion object{
        fun factory(
            chimpService: ChimpService,
            preferences: PreferencesRepository
        ) = viewModelFactory {
            AuthenticationViewModel(chimpService, preferences)
        }
    }

    private val _ioStateFlow: MutableStateFlow<IOState<UserInfo?>> = MutableStateFlow(AuthState.LoginMode())

    val ioState: Flow<IOState<UserInfo?>>
        get() = _ioStateFlow.asStateFlow()

    private suspend fun loginProcess(username: String, password: String) {
        runCatching {
            checkLoginInput(username, password)
            chimpService.userService.login(username, password)
        }
            .onSuccess { userInfo ->
                android.util.Log.d("AuthenticationViewModel", "Login success: $userInfo")
                _ioStateFlow.value = loadSuccess(userInfo)
                updateUserInfo()
            }
            .onFailure { error -> _ioStateFlow.value = AuthState.LoginMode(error) }
    }

    fun signup(username: String, password: String, invitationCode: String) {
        require(_ioStateFlow.value !is IOState.Loading){ "The current state is loading" }
        _ioStateFlow.value = loading()
        viewModelScope.launch {
            runCatching {
                checkSignUpInput(username, password, invitationCode)
                chimpService.userService.register(username, password, invitationCode)
            }
                .onSuccess {  loginProcess(username, password) }
                .onFailure { error -> _ioStateFlow.value = AuthState.SignUpMode(error) }
        }
    }

    fun login(username: String, password: String) {
        require(_ioStateFlow.value !is IOState.Loading){ "The current state is loading" }
        _ioStateFlow.value = loading()
        viewModelScope.launch {
            loginProcess(username, password)
        }
    }

    private suspend fun updateUserInfo() {
        require(_ioStateFlow.value !is IOState.Saved) { "The current state is not saved" }
        val userInfo = _ioStateFlow.value.getOrNull() ?: throw IllegalArgumentException("The current state is not saved")
        android.util.Log.d("AuthenticationViewModel", "Updating user info: $userInfo")
        _ioStateFlow.value = saving()
        val result = runCatching {
            preferences.setUserInfo(userInfo)
            userInfo
        }
        _ioStateFlow.value = saved(result)
        android.util.Log.d("AuthenticationViewModel", "Saved user info: $userInfo")
    }

    fun reset(){
        require(_ioStateFlow.value is IOState.Saved) { "The current state is not saved" }
        _ioStateFlow.value = AuthState.LoginMode()
    }

    fun changeMode(){
        require(_ioStateFlow.value is AuthState.LoginMode || _ioStateFlow.value is AuthState.SignUpMode) { "The current mode is not login nor signup" }

        if(_ioStateFlow.value is AuthState.LoginMode){
            _ioStateFlow.value = AuthState.SignUpMode()
        }else{
            _ioStateFlow.value = AuthState.LoginMode()
        }
    }

    fun clearError(){
        require(_ioStateFlow.value is AuthState.LoginMode) { "The current mode is not login nor signup" }
        if(_ioStateFlow.value is AuthState.SignUpMode){
            _ioStateFlow.value = AuthState.SignUpMode()
        }else{
            _ioStateFlow.value = AuthState.LoginMode()
        }
    }
}