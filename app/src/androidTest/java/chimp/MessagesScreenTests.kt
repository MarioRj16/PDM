package chimp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.messages.MessagesScreen
import pdm.chimp.ui.screens.messages.MessagesScreenTags
import pdm.chimp.ui.screens.messages.createRandomMessageModels

class MessagesScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val dummyUser = UserOutputModel(1, "user1")
    private val dummyMessages = createRandomMessageModels(dummyUser)

    @Test
    fun testBackButtonIsDisplayedAndClickable() {
        var backButtonClicked = false
        composeTestRule.setContent {
            MessagesScreen(
                messages = dummyMessages,
                user = dummyUser,
                onSendMessage = {},
                onGoBack = { backButtonClicked = true },
                onGoSettings = {},
                userRole = "owner"
            )
        }

        composeTestRule.onNodeWithTag(MessagesScreenTags.BackButton).assertIsDisplayed()
        composeTestRule.onNodeWithTag(MessagesScreenTags.BackButton).performClick()
        assert(backButtonClicked)
    }

    @Test
    fun testSettingsButtonIsDisplayedAndClickable() {
        var settingsButtonClicked = false
        composeTestRule.setContent {
            MessagesScreen(
                messages = dummyMessages,
                user = dummyUser,
                onSendMessage = {},
                onGoBack = {},
                onGoSettings = { settingsButtonClicked = true },
                userRole = "owner"
            )
        }

        composeTestRule.onNodeWithTag(MessagesScreenTags.SettingsButton).assertIsDisplayed()
        composeTestRule.onNodeWithTag(MessagesScreenTags.SettingsButton).performClick()
        assert(settingsButtonClicked)
    }

    @Test
    fun testMessageListDisplaysMessages() {
        composeTestRule.setContent {
            MessagesScreen(
                messages = dummyMessages,
                user = dummyUser,
                onSendMessage = {},
                onGoBack = {},
                onGoSettings = {},
                userRole = "owner"
            )
        }

        composeTestRule.onNodeWithTag(MessagesScreenTags.MessageList).assertIsDisplayed()
    }

    @Test
    fun testSendButtonSendsMessage() {
        var sentMessage = ""
        composeTestRule.setContent {
            MessagesScreen(
                messages = dummyMessages,
                user = dummyUser,
                onSendMessage = { sentMessage = it },
                onGoBack = {},
                onGoSettings = {},
                userRole = "owner"
            )
        }

        val messageText = "New message"
        composeTestRule.onNodeWithTag(MessagesScreenTags.MessageTextField).performTextInput(messageText)
        composeTestRule.onNodeWithTag(MessagesScreenTags.SendButton).performClick()

        assert(sentMessage == messageText)
    }

    @Test
    fun testSendButtonDisabledForNonMembers() {
        composeTestRule.setContent {
            MessagesScreen(
                messages = dummyMessages,
                user = dummyUser,
                onSendMessage = {},
                onGoBack = {},
                onGoSettings = {},
                userRole = "viewer"
            )
        }

        composeTestRule.onNodeWithTag(MessagesScreenTags.MessageTextField).assertIsNotEnabled()
        composeTestRule.onNodeWithTag(MessagesScreenTags.SendButton).assertIsNotEnabled()
    }
}