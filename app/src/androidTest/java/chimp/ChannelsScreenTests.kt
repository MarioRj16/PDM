package chimp

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import pdm.chimp.DEFAULT_PAGE
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.channels.ChannelsScreen
import pdm.chimp.ui.screens.channels.ChannelsScreenTags

class ChannelsScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val mockChannels = ChannelListOutputModel(
        channels = listOf(
            ChannelOutputModel(1, "Channel 1", UserOutputModel(1, "User 1"), "", true, MembershipListOutputModel(listOf(), 0)),
            ChannelOutputModel(2, "Channel 2", UserOutputModel(2, "User 2"), "", true, MembershipListOutputModel(listOf(), 0))
        ),
        page = DEFAULT_PAGE,
        totalPages = 0,
        totalSize = 2
    )

    @Test
    fun channelsScreen_allElementsAreDisplayed() {
        composeTestRule.setContent {
            ChannelsScreen(
                channels = mockChannels,
                onGoBack = {},
                onGoToChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(ChannelsScreenTags.TopAppBar).assertExists()
        composeTestRule.onNodeWithTag(ChannelsScreenTags.GoBackButton).assertExists()
        composeTestRule.onNodeWithTag(ChannelsScreenTags.ChannelList).assertExists()
    }

    @Test
    fun channelsScreen_channelItemIsClickable() {
        var selectedChannelId = -1

        composeTestRule.setContent {
            ChannelsScreen(
                channels = mockChannels,
                onGoBack = {},
                onGoToChannel = { channelId -> selectedChannelId = channelId }
            )
        }

        composeTestRule.onNodeWithTag("${ChannelsScreenTags.ChannelItem}1").performClick()
        assertEquals(1, selectedChannelId)
    }
}
