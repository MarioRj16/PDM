package chimp

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pdm.chimp.ui.screens.about.ABOUT_GITHUB_REPO_TAG
import pdm.chimp.ui.screens.about.ABOUT_TITLE_TAG
import pdm.chimp.ui.screens.about.AboutScreen
import pdm.chimp.ui.screens.about.authors
import pdm.chimp.ui.screens.about.components.ABOUT_AUTHOR_TAG

class AboutScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun aboutScreen_displaysTitle() {
        composeTestRule.setContent {
            AboutScreen(
                onOpenUrl = {},
                onSendEmail = {},
                onGoBack = {}
            )
        }

        composeTestRule.onNodeWithTag(ABOUT_TITLE_TAG).assertIsDisplayed()
    }

    @Test
    fun aboutScreen_displaysAuthors() {
        composeTestRule.setContent {
            AboutScreen(
                onOpenUrl = {},
                onSendEmail = {},
                onGoBack = {}
            )
        }

        composeTestRule.onAllNodesWithTag(ABOUT_AUTHOR_TAG).assertCountEquals(authors.size)
    }


    @Test
    fun aboutScreen_displaysGithubRepo() {
        composeTestRule.setContent {
            AboutScreen(
                onOpenUrl = {},
                onSendEmail = {},
                onGoBack = {}
            )
        }

        composeTestRule.onNodeWithTag(ABOUT_GITHUB_REPO_TAG).assertIsDisplayed()
    }
}