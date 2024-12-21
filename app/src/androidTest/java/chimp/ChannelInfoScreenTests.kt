package chimp

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import pdm.chimp.domain.MembershipRole
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MembershipOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.channelinfo.ChannelInfoScreen
import pdm.chimp.ui.screens.channelinfo.ChannelInfoScreenTags

class ChannelInfoScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val mockChannel = ChannelOutputModel(1, "Channel 1", UserOutputModel(1, "User1"), "", true, MembershipListOutputModel(listOf(), 0))
    private val mockMembers = MembershipListOutputModel(
        size = 4,
        memberships = listOf(
            MembershipOutputModel(1, UserOutputModel(1, "User1"), 1, MembershipRole.OWNER.role, ""),
            MembershipOutputModel(2, UserOutputModel(2, "User2"), 1, MembershipRole.MEMBER.role, ""),
            MembershipOutputModel(3, UserOutputModel(3, "User3"), 1, MembershipRole.VIEWER.role, ""),
            MembershipOutputModel(4, UserOutputModel(4, "User4"), 1, MembershipRole.MEMBER.role, "")
        ),
    )

    @Test
    fun channelInfoScreen_allElementsAreDisplayed() {
        composeTestRule.setContent {
            ChannelInfoScreen(
                currentUser = UserOutputModel(1, "CurrentUser"),
                currentUserRole = MembershipRole.OWNER.role,
                channel = mockChannel,
                members = mockMembers,
                onInviteMember = { _, _ -> },
                onLeaveChannel = {},
                onGoBack = {}
            )
        }

        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.TopAppBar).assertExists()
        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.MembersList).assertExists()
        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.InviteMemberButton).assertExists()
        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.LeaveChannelButton).assertExists()
    }

    @Test
    fun channelInfoScreen_inviteMemberButtonOpensDialog() {
        composeTestRule.setContent {
            ChannelInfoScreen(
                currentUser = UserOutputModel(1, "CurrentUser"),
                currentUserRole = MembershipRole.OWNER.role,
                channel = mockChannel,
                members = mockMembers,
                onInviteMember = { _, _ -> },
                onLeaveChannel = {},
                onGoBack = {}
            )
        }

        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.InviteMemberButton).performClick()
        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.InviteDialogUsernameField).assertExists()
    }

    @Test
    fun channelInfoScreen_leaveChannelButtonWorks() {
        var leaveChannelCalled = false

        composeTestRule.setContent {
            ChannelInfoScreen(
                currentUser = UserOutputModel(1, "CurrentUser"),
                currentUserRole = MembershipRole.OWNER.role,
                channel = mockChannel,
                members = mockMembers,
                onInviteMember = { _, _ -> },
                onLeaveChannel = { leaveChannelCalled = true },
                onGoBack = {}
            )
        }

        composeTestRule.onNodeWithTag(ChannelInfoScreenTags.LeaveChannelButton).performClick()
        assertEquals(true, leaveChannelCalled)
    }
}
