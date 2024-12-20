package pdm.chimp.http.services

import io.ktor.client.plugins.sse.sse
import io.ktor.client.request.bearerAuth
import kotlinx.serialization.json.Json
import pdm.chimp.PORT
import pdm.chimp.URI
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.domain.service.ChannelService
import pdm.chimp.http.utils.ApiConnection
import pdm.chimp.http.utils.Method
import pdm.chimp.http.utils.callApi
import pdm.chimp.models.input.ChannelSearchInputModel
import pdm.chimp.models.input.InvitationInputModel
import pdm.chimp.models.input.MessageInputModel
import pdm.chimp.models.output.ChannelCreateOutputModel
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.MessageOutputModel


class APIChannelService(
    private val apiConnection: ApiConnection,
    private val preferencesRepository: PreferencesRepository
): ChannelService {
    private val apiBaseUrl = "api/channel"

    override suspend fun createChannel(
        channelName: String,
        isPublic: Boolean,
        token: String
    ): ChannelCreateOutputModel {
        return apiConnection.callApi<ChannelSearchInputModel, ChannelCreateOutputModel>(
            method = Method.POST,
            url = apiBaseUrl,
            data = ChannelSearchInputModel(channelName, isPublic),
            token = token
        )
    }

    override suspend fun listenToAllChannels(token: String) {
        try{
            apiConnection.client.sse(
                host = URI,
                port = PORT,
                path = "$apiBaseUrl/channel/listen",
                request = {
                    bearerAuth(token)
                }
            ) {
                 while(true){
                     incoming.collect { event ->
                         val messageEvent = Json.decodeFromString<MessageOutputModel>(event.data!!)
                         preferencesRepository.addMessage(messageEvent)
                     }
                 }
            }
            apiConnection.client.close()
        } catch (e: Exception){
        // TODO: Handle exception
        }
    }

    override suspend fun getChannel(channelId: Int, token: String): ChannelOutputModel {
        return apiConnection.callApi<Unit, ChannelOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/$channelId/settings",
            token = token
        )
    }

    override suspend fun listJoinedChannels(
        page: Int,
        pageSize: Int,
        token: String
    ): ChannelListOutputModel {
        return apiConnection.callApi<Unit, ChannelListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl?page=$page&pageSize=$pageSize",
            token = token
        )
    }

    override suspend fun searchChannels(
        channelName: String,
        page: Int,
        pageSize: Int,
        token: String
    ): ChannelListOutputModel {
        return apiConnection.callApi<ChannelSearchInputModel, ChannelListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/search?channelName=$channelName&page=$page&pageSize=$pageSize",
            token = token
        )
    }

    override suspend fun joinChannel(channelId: Int, token: String) {
        apiConnection.callApi<Unit, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/$channelId/join",
            token = token
        )
    }

    override suspend fun listMessages(channelId: Int, token: String): MessageListOutputModel {
        return apiConnection.callApi<Unit, MessageListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/$channelId",
            token = token
        )
    }

    override suspend fun sendMessage(channelId: Int, token: String, messageContent: String) {
        apiConnection.callApi<MessageInputModel, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/$channelId",
            data = MessageInputModel(messageContent),
            token = token
        )
    }

    override suspend fun inviteMember(
        channelId: Int,
        inviteeUsername: String,
        inviteeRole: String,
        token: String
    ) {
        apiConnection.callApi<InvitationInputModel, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/$channelId/members",
            data = InvitationInputModel(inviteeUsername, inviteeRole),
            token = token
        )
    }

    override suspend fun listInvitations(
        page: Int,
        pageSize: Int,
        token: String
    ): InvitationsListOutputModel {
        return apiConnection.callApi<Unit, InvitationsListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/invitations?page=$page&pageSize=$pageSize",
            token = token
        )
    }

    override suspend fun acceptInvitation(invitationId: Int, token: String) {
        apiConnection.callApi<Unit, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/invitations/$invitationId/accept",
            token = token
        )
    }

    override suspend fun declineInvitation(invitationId: Int, token: String) {
        apiConnection.callApi<Unit, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/invitations/$invitationId/decline",
            token = token
        )
    }

    override suspend fun leaveChannel(channelId: Int, token: String) {
        apiConnection.callApi<Unit, Unit>(
            method = Method.DELETE,
            url = "$apiBaseUrl/$channelId/members",
            token = token
        )
    }
}