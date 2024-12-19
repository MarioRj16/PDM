package pdm.chimp.http.services

import pdm.chimp.domain.service.UserService
import pdm.chimp.http.utils.ApiConnection
import pdm.chimp.http.utils.Method
import pdm.chimp.http.utils.callApi
import pdm.chimp.models.input.LoginInputModel
import pdm.chimp.models.input.UserCreateInputModel
import pdm.chimp.models.output.LoginOutputModel
import pdm.chimp.models.output.RegistrationInvitationCreateOutputModel
import pdm.chimp.models.output.UserOutputModel

class APIUserService(private val apiConnection: ApiConnection): UserService {
    private val apiBaseUrl = "api/users"

    override suspend fun home(token: String): UserOutputModel {
        return apiConnection.callApi<Unit, UserOutputModel>(Method.GET, "$apiBaseUrl/me", token = token)
    }

    override suspend fun login(username: String, password: String): LoginOutputModel {
        return apiConnection.callApi<LoginInputModel, LoginOutputModel>(Method.POST, "$apiBaseUrl/login", LoginInputModel(username, password))
    }

    override suspend fun logout(token: String) {
        return apiConnection.callApi<Unit, Unit>(Method.POST, "$apiBaseUrl/logout", token = token)
    }

    override suspend fun register(
        username: String,
        password: String,
        invitationCode: String
    ): UserOutputModel {
        return apiConnection.callApi<UserCreateInputModel, UserOutputModel>(Method.POST, apiBaseUrl, data = UserCreateInputModel(username, password, invitationCode))
    }

    override suspend fun invite(token: String): RegistrationInvitationCreateOutputModel {
        return apiConnection.callApi<Unit, RegistrationInvitationCreateOutputModel>(Method.POST, "$apiBaseUrl/invite", token = token)
    }

}