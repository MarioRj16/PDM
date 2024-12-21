package chimp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import pdm.chimp.ui.screens.home.HomeScreenTags
import pdm.chimp.ui.screens.home.HomeScreen
import pdm.chimp.ui.screens.home.HomeViewModel

class HomeScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testGuestWelcomeMessageAndLoginButtonDisplayed() {
        composeTestRule.setContent {
            HomeScreen(
                loggedIn = false,
                username = "",
                onSearchChannelsClick = {},
                onFetchChannelsClick = {},
                onCreateChannel = { _, _ -> },
                onFetchInvitationsClick = {},
                onInviteUserClick = { "" },
                onLoginClick = {},
                onLogoutClick = {},
                onAboutClick = {},
                loadingState = HomeViewModel.HomeLoadingState.LOADED
            )
        }

        composeTestRule.onNodeWithTag(HomeScreenTags.WelcomeText)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.LoginButton)
            .assertIsDisplayed()
    }

    @Test
    fun testLoggedInWelcomeMessageAndButtonsDisplayed() {
        composeTestRule.setContent {
            HomeScreen(
                loggedIn = true,
                username = "John Doe",
                onSearchChannelsClick = {},
                onFetchChannelsClick = {},
                onCreateChannel = { _, _ -> },
                onFetchInvitationsClick = {},
                onInviteUserClick = { "" },
                onLoginClick = {},
                onLogoutClick = {},
                onAboutClick = {},
                loadingState = HomeViewModel.HomeLoadingState.LOADED
            )
        }

        composeTestRule.onNodeWithTag(HomeScreenTags.WelcomeText)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.FetchChannelsButton)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.SearchChannelsButton)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.CreateChannelButton)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.FetchInvitationsButton)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.InviteUserButton)
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag(HomeScreenTags.LogoutButton)
            .assertIsDisplayed()
    }

    @Test
    fun testClickingInviteUserDisplaysInviteDialog() {
        composeTestRule.setContent {
            HomeScreen(
                loggedIn = true,
                username = "John Doe",
                onSearchChannelsClick = {},
                onFetchChannelsClick = {},
                onCreateChannel = { _, _ -> },
                onFetchInvitationsClick = {},
                onInviteUserClick = { "Invite Link" },
                onLoginClick = {},
                onLogoutClick = {},
                onAboutClick = {},
                loadingState = HomeViewModel.HomeLoadingState.LOADED
            )
        }

        composeTestRule.onNodeWithTag(HomeScreenTags.InviteUserButton)
            .performClick()

        composeTestRule.onNodeWithTag(HomeScreenTags.InviteDialog)
            .assertIsDisplayed()
    }

    @Test
    fun testClickingCreateChannelDisplaysCreateChannelDialog() {
        composeTestRule.setContent {
            HomeScreen(
                loggedIn = true,
                username = "John Doe",
                onSearchChannelsClick = {},
                onFetchChannelsClick = {},
                onCreateChannel = { _, _ -> },
                onFetchInvitationsClick = {},
                onInviteUserClick = { "" },
                onLoginClick = {},
                onLogoutClick = {},
                onAboutClick = {},
                loadingState = HomeViewModel.HomeLoadingState.LOADED
            )
        }

        composeTestRule.onNodeWithTag(HomeScreenTags.CreateChannelButton)
            .performClick()

        composeTestRule.onNodeWithTag(HomeScreenTags.CreateChannelDialog)
            .assertIsDisplayed()
    }

    @Test
    fun testAboutButtonIsDisplayedAndClickable() {
        var aboutClicked = false

        composeTestRule.setContent {
            HomeScreen(
                loggedIn = false,
                username = "",
                onSearchChannelsClick = {},
                onFetchChannelsClick = {},
                onCreateChannel = { _, _ -> },
                onFetchInvitationsClick = {},
                onInviteUserClick = { "" },
                onLoginClick = {},
                onLogoutClick = {},
                onAboutClick = { aboutClicked = true },
                loadingState = HomeViewModel.HomeLoadingState.LOADED
            )
        }

        composeTestRule.onNodeWithTag(HomeScreenTags.AboutButton)
            .assertIsDisplayed()
            .performClick()

        assert(aboutClicked)
    }
}
