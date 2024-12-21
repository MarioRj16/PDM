package chimp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import pdm.chimp.ui.screens.invitations.InvitationsScreen
import pdm.chimp.ui.screens.invitations.InvitationsScreenTags
import pdm.chimp.ui.screens.invitations.acceptInvite
import pdm.chimp.ui.screens.invitations.declineInvite
import pdm.chimp.ui.screens.invitations.loadNextPage
import pdm.chimp.ui.screens.invitations.loadPreviousPage
import pdm.chimp.ui.screens.invitations.mockInvitations
import pdm.chimp.ui.screens.invitations.onBackClick

class InvitationsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testBackButtonClick() {
        composeTestRule.setContent {
            InvitationsScreen(
                invitations = mockInvitations,
                loadPreviousPage = loadPreviousPage,
                loadNextPage = loadNextPage,
                acceptInvite = acceptInvite,
                declineInvite = declineInvite,
                onBackClick = onBackClick
            )
        }

        // Click the back button and verify that the callback is invoked
        composeTestRule.onNodeWithTag(InvitationsScreenTags.BackButton).performClick()

        // Verify the expected behavior (e.g., onBackClick was called)
        // Since we don't have an actual implementation of mockOnBackClick here, you'd check the side effect or
        // use a mock framework to verify this behavior.
    }

    @Test
    fun testAcceptButtonClick() {
        composeTestRule.setContent {
            InvitationsScreen(
                invitations = mockInvitations,
                loadPreviousPage = loadPreviousPage,
                loadNextPage = loadNextPage,
                acceptInvite = acceptInvite,
                declineInvite = declineInvite,
                onBackClick = onBackClick
            )
        }

        // Click the "Accept" button for the first invitation
        composeTestRule.onNodeWithTag("${InvitationsScreenTags.AcceptButton}-1").performClick()

        // Verify the acceptInvite callback was invoked with the correct channelId
        // Here you could use a mock framework to verify this interaction
    }

    @Test
    fun testDeclineButtonClick() {
        composeTestRule.setContent {
            InvitationsScreen(
                invitations = mockInvitations,
                loadPreviousPage = loadPreviousPage,
                loadNextPage = loadNextPage,
                acceptInvite = acceptInvite,
                declineInvite = declineInvite,
                onBackClick = onBackClick
            )
        }

        // Click the "Decline" button for the first invitation
        composeTestRule.onNodeWithTag("${InvitationsScreenTags.DeclineButton}-1").performClick()

        // Verify the declineInvite callback was invoked with the correct channelId
        // Here you could use a mock framework to verify this interaction
    }

    @Test
    fun testPaginationFooterVisibility() {
        composeTestRule.setContent {
            InvitationsScreen(
                invitations = mockInvitations,
                loadPreviousPage = loadPreviousPage,
                loadNextPage = loadNextPage,
                acceptInvite = acceptInvite,
                declineInvite = declineInvite,
                onBackClick = onBackClick
            )
        }

        composeTestRule.onNodeWithTag(InvitationsScreenTags.PaginationFooter)
            .assertIsDisplayed()
    }
}
