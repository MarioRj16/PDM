package pdm.chimp.http.services

import okhttp3.OkHttpClient
import pdm.chimp.domain.service.UserService
import pdm.chimp.http.utils.Method
import pdm.chimp.http.utils.callApi
import pdm.chimp.models.input.LoginInputModel
import pdm.chimp.models.input.UserCreateInputModel
import pdm.chimp.models.output.LoginOutputModel
import pdm.chimp.models.output.RegistrationInvitationCreateOutputModel
import pdm.chimp.models.output.UserOutputModel

class APIUserService (
    private val client: OkHttpClient,
    private val apiBaseUrl: String
): UserService{

    override suspend fun home(token: String): UserOutputModel {
        return callApi<Unit, UserOutputModel>(Method.GET, "api/users/me", token = token)
    }

    override suspend fun login(username: String, password: String): LoginOutputModel {
        val res = callApi<LoginInputModel, LoginOutputModel>(Method.POST, "api/users/login", LoginInputModel(username, password))
        return res
    }

    override suspend fun logout(token: String) {
        val res = callApi<Unit, Unit>(Method.POST, "api/users/logout", token = token)
    }

    override suspend fun register(
        username: String,
        password: String,
        invitationCode: String
    ): UserOutputModel {
        return callApi<UserCreateInputModel, UserOutputModel>(Method.POST, "api/users", data = UserCreateInputModel(username, password, invitationCode))
    }

    override suspend fun invite(token: String): RegistrationInvitationCreateOutputModel {
        return callApi<Unit, RegistrationInvitationCreateOutputModel>(Method.POST, "api/users/invite", token = token)
    }

}