package pdm.chimp.http.services

import pdm.chimp.domain.service.ChannelService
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

class APIChannelService: ChannelService {
    private val apiBaseUrl = "api/channels"

    override suspend fun createChannel(
        channelName: String,
        isPublic: Boolean,
        token: String
    ): ChannelCreateOutputModel {
        return callApi<ChannelSearchInputModel, ChannelCreateOutputModel>(
            method = Method.POST,
            url = apiBaseUrl,
            data = ChannelSearchInputModel(channelName, isPublic),
            token = token
        )
    }

    override suspend fun listenToAllChannels() {
        TODO("Not yet implemented")
    }

    override suspend fun getChannel(channelId: Int, token: String): ChannelOutputModel {
        return callApi<Unit, ChannelOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/$channelId",
            token = token
        )
    }

    override suspend fun listJoinedChannels(
        page: Int,
        pageSize: Int,
        token: String
    ): ChannelListOutputModel {
        return callApi<Unit, ChannelListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/joined?page=$page&pageSize=$pageSize",
            token = token
        )
    }

    override suspend fun searchChannels(
        channelName: String,
        page: Int,
        pageSize: Int,
        token: String
    ): ChannelListOutputModel {
        return callApi<ChannelSearchInputModel, ChannelListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/search?name=$channelName&page=$page&pageSize=$pageSize",
            token = token
        )
    }

    override suspend fun joinChannel(channelId: Int, token: String) {
        callApi<Unit, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/$channelId/join",
            token = token
        )
    }

    override suspend fun listMessages(channelId: Int, token: String): MessageListOutputModel {
        return callApi<Unit, MessageListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/$channelId/messages",
            token = token
        )
    }

    override suspend fun sendMessage(channelId: Int, token: String, messageContent: String) {
        callApi<MessageInputModel, Unit>(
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
        callApi<InvitationInputModel, Unit>(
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
        return callApi<Unit, InvitationsListOutputModel>(
            method = Method.GET,
            url = "$apiBaseUrl/invitations?page=$page&pageSize=$pageSize",
            token = token
        )
    }

    override suspend fun acceptInvitation(invitationId: Int, token: String) {
        callApi<Unit, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/invitations/$invitationId/accept",
            token = token
        )
    }

    override suspend fun declineInvitation(invitationId: Int, token: String) {
        callApi<Unit, Unit>(
            method = Method.POST,
            url = "$apiBaseUrl/invitations/$invitationId/decline",
            token = token
        )
    }

    override suspend fun leaveChannel(channelId: Int, token: String) {
        callApi<Unit, Unit>(
            method = Method.DELETE,
            url = "$apiBaseUrl/$channelId/members",
            token = token
        )
    }
}