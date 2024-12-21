package chimp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test
import pdm.chimp.ui.screens.searchchannels.SearchScreen
import pdm.chimp.ui.screens.searchchannels.SearchScreenTags
import pdm.chimp.ui.screens.searchchannels.mockChannelOutputModel

class SearchScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testBackButtonIsDisplayedAndClickable() {
        var backButtonClicked = false
        composeTestRule.setContent {
            SearchScreen(
                channels = mockChannelOutputModel,
                searchChannels = { _, _, _ -> mockChannelOutputModel },
                joinChannel = {},
                navigateToChannel = {},
                currentUserId = 1,
                onGoBack = { backButtonClicked = true },
                page = 1,
                pageSize = 10,
                searchTerm = ""
            )
        }

        composeTestRule.onNodeWithTag(SearchScreenTags.BackButton).assertIsDisplayed()
        composeTestRule.onNodeWithTag(SearchScreenTags.BackButton).performClick()
        assert(backButtonClicked)
    }

    @Test
    fun testSearchFieldAndButtonFunctionality() {
        var searchedTerm = ""
        composeTestRule.setContent {
            SearchScreen(
                channels = mockChannelOutputModel,
                searchChannels = { term, _, _ ->
                    searchedTerm = term
                    mockChannelOutputModel
                },
                joinChannel = {},
                navigateToChannel = {},
                currentUserId = 1,
                onGoBack = {},
                page = 1,
                pageSize = 10,
                searchTerm = ""
            )
        }

        composeTestRule.onNodeWithTag(SearchScreenTags.SearchField).performTextInput("test")
        composeTestRule.onNodeWithTag(SearchScreenTags.SearchButton).performClick()
        assert(searchedTerm == "test")
    }

    @Test
    fun testChannelListDisplaysItems() {
        composeTestRule.setContent {
            SearchScreen(
                channels = mockChannelOutputModel,
                searchChannels = { _, _, _ -> mockChannelOutputModel },
                joinChannel = {},
                navigateToChannel = {},
                currentUserId = 1,
                onGoBack = {},
                page = 1,
                pageSize = 10,
                searchTerm = ""
            )
        }

        composeTestRule.onNodeWithTag(SearchScreenTags.ChannelList).assertIsDisplayed()
        mockChannelOutputModel.channels.forEach { channel ->
            composeTestRule.onNodeWithTag(SearchScreenTags.ChannelList).assertIsDisplayed()
        }
    }
}
