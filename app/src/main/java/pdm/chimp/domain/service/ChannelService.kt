package pdm.chimp.domain.service

import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.models.output.ChannelCreateOutputModel
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.MessageOutputModel

interface ChannelService {
    suspend fun createChannel(channelName: String, isPublic: Boolean, token: String): ChannelCreateOutputModel

    suspend fun listenToAllChannels(token: String, onEventReceived: (MessageOutputModel) -> Unit)

    suspend fun getChannel(channelId: Int, token: String): ChannelOutputModel

    suspend fun listJoinedChannels(page: Int, pageSize: Int, token: String): ChannelListOutputModel

    suspend fun searchChannels(channelName: String, page: Int, pageSize: Int, token: String): ChannelListOutputModel

    suspend fun joinChannel(channelId: Int, token: String)

    suspend fun listMessages(channelId: Int, token: String): MessageListOutputModel

    suspend fun sendMessage(channelId: Int, token: String, messageContent: String)

    suspend fun inviteMember(channelId: Int, inviteeUsername: String, inviteeRole: String, token: String)

    suspend fun listInvitations(page: Int, pageSize: Int, token: String): InvitationsListOutputModel

    suspend fun acceptInvitation(invitationId: Int, token: String)

    suspend fun declineInvitation(invitationId: Int, token: String)

    suspend fun leaveChannel(channelId: Int, token: String)
}