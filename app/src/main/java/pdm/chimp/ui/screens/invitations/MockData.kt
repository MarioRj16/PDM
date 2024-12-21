package pdm.chimp.ui.screens.invitations

import pdm.chimp.models.output.ChannelInvitationOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.InvitationsListOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MembershipOutputModel
import pdm.chimp.models.output.UserOutputModel

val mockInvitations = InvitationsListOutputModel(
    hasNext = false,
    hasPrevious = false,
    page = 1,
    pageSize = 10,
    totalPages = 1,
    totalSize = 10,
    previousPage = null,
    nextPage = null,
    invitations = listOf(
        ChannelInvitationOutputModel(
            channelInvitationId = 1,
            role = "Owner",
            inviter = UserOutputModel(userId = 1, username = "inviter"),
            channel = ChannelOutputModel(
                channelId = 1,
                channelName = "Channel 1",
                owner = UserOutputModel(userId = 2, username = "owner"),
                createdAt = "2021-09-01T12:00:00",
                isPublic = true,
                members = MembershipListOutputModel(
                    memberships = listOf(
                        MembershipOutputModel(
                            membershipId = 1,
                            user = UserOutputModel(userId = 1, username = "member"),
                            channelId = 1,
                            role = "Member",
                            joinedAt = "2021-09-01T12:00:00"
                        )
                    ),
                    size = 1
                )
            ),
            createdAt = "2021-09-01T12:00:00",
            inviteeId = 1
        )
    )
)

val loadPreviousPage = { /* Mock function */ }
val loadNextPage = { /* Mock function */ }
val acceptInvite = { _: Int -> /* Mock function */ }
val declineInvite = { _: Int -> /* Mock function */ }
val onBackClick = { /* Mock function */ }