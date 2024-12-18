package pdm.chimp.domain.service

import pdm.chimp.models.output.LoginOutputModel
import pdm.chimp.models.output.RegistrationInvitationCreateOutputModel
import pdm.chimp.models.output.UserOutputModel

interface UserService {
    suspend fun home(token: String): UserOutputModel

    suspend fun login(
        username: String,
        password: String
    ): LoginOutputModel

    suspend fun logout(token: String)

    suspend fun register(
        username: String,
        password: String,
        invitationCode: String
    ): UserOutputModel

    suspend fun invite(
        token: String
    ): RegistrationInvitationCreateOutputModel
}