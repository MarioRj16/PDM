package chimp

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import pdm.chimp.ui.screens.authentication.REGISTER_ALERT_DIALOG_TAG
import pdm.chimp.ui.screens.authentication.REGISTER_BUTTON_TAG
import pdm.chimp.ui.screens.authentication.REGISTER_INVITATION_TOKEN_TAG
import pdm.chimp.ui.screens.authentication.REGISTER_PASSWORD_CONFIRM_TAG
import pdm.chimp.ui.screens.authentication.REGISTER_PASSWORD_TAG
import pdm.chimp.ui.screens.authentication.REGISTER_REDIRECT_LOGIN_TAG
import pdm.chimp.ui.screens.authentication.REGISTER_USERNAME_TAG
import pdm.chimp.ui.screens.authentication.RegisterScreen

class RegisterScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val onRegisterState = mutableStateOf(Triple("", "", ""))
    private val onRedirectLoginState = mutableStateOf(false)

    @Test
    fun registerScreen_showsError_whenPasswordsDoNotMatch() {
        composeTestRule.setContent {
            RegisterScreen(
                onRegister = { _, _, _ -> /* No-op for this test */ },
                onRedirectLogin = { /* No-op for this test */ }
            )
        }

        // Fill out the form
        composeTestRule.onNodeWithTag(REGISTER_USERNAME_TAG).performTextInput("testuser")
        composeTestRule.onNodeWithTag(REGISTER_PASSWORD_TAG).performTextInput("password123")
        composeTestRule.onNodeWithTag(REGISTER_PASSWORD_CONFIRM_TAG).performTextInput("password124")
        composeTestRule.onNodeWithTag(REGISTER_INVITATION_TOKEN_TAG).performTextInput("INV123")

        // Click the register button
        composeTestRule.onNodeWithTag(REGISTER_BUTTON_TAG).performClick()

        // Verify the alert dialog appears
        composeTestRule.onNodeWithTag(REGISTER_ALERT_DIALOG_TAG).assertExists()
        assertEquals(Triple("", "", ""), onRegisterState.value) // Verify no registration occurred
    }

    @Test
    fun registerScreen_callsOnRegister_whenPasswordsMatch() {
        composeTestRule.setContent {
            RegisterScreen(
                onRegister = { username, password, token ->
                    onRegisterState.value = Triple(username, password, token)
                },
                onRedirectLogin = { /* No-op for this test */ }
            )
        }

        // Fill out the form
        composeTestRule.onNodeWithTag(REGISTER_USERNAME_TAG).performTextInput("testuser")
        composeTestRule.onNodeWithTag(REGISTER_PASSWORD_TAG).performTextInput("password123")
        composeTestRule.onNodeWithTag(REGISTER_PASSWORD_CONFIRM_TAG).performTextInput("password123")
        composeTestRule.onNodeWithTag(REGISTER_INVITATION_TOKEN_TAG).performTextInput("INV123")

        composeTestRule.onNodeWithTag(REGISTER_BUTTON_TAG).performClick()
        assertEquals(Triple("testuser", "password123", "INV123"), onRegisterState.value)
    }

    @Test
    fun registerScreen_redirectsToLogin_whenLinkClicked() {
        composeTestRule.setContent {
            RegisterScreen(
                onRegister = { _, _, _ -> /* No-op for this test */ },
                onRedirectLogin = { onRedirectLoginState.value = true }
            )
        }

        composeTestRule.onNodeWithTag(REGISTER_REDIRECT_LOGIN_TAG).performClick()
        assertEquals(true, onRedirectLoginState.value)
    }
}
