package pdm.chimp.domain

sealed class AuthState<out T>(
    private val error: Throwable? = null
) : IOState<T> {


    data class LoginMode(val error: Throwable? = null) : AuthState<Nothing>(error)


    data class SignUpMode(val error: Throwable? = null) : AuthState<Nothing>(error)


    fun getLastError(): Throwable? = error
}