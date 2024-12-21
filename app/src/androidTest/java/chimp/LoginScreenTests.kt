package chimp

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import pdm.chimp.ui.screens.authentication.LOGIN_BUTTON_TAG
import pdm.chimp.ui.screens.authentication.LOGIN_NO_ACCOUNT_TITLE_TAG
import pdm.chimp.ui.screens.authentication.LOGIN_PASSWORD_TAG
import pdm.chimp.ui.screens.authentication.LOGIN_REDIRECT_REGISTER_TAG
import pdm.chimp.ui.screens.authentication.LOGIN_TITLE_TAG
import pdm.chimp.ui.screens.authentication.LOGIN_USERNAME_TAG
import pdm.chimp.ui.screens.authentication.LoginScreen

class LoginScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val onLoginState = mutableStateOf(Pair("", ""))
    private val onRedirectRegisterState = mutableStateOf(false)

    @Test
    fun loginScreen_allElementsAreDisplayed() {
        composeTestRule.setContent {
            LoginScreen(
                onRedirectRegister = { /* No-op */ },
                onLogin = { _, _ -> /* No-op */ }
            )
        }

        composeTestRule.onNodeWithTag(LOGIN_TITLE_TAG).assertExists()
        composeTestRule.onNodeWithTag(LOGIN_USERNAME_TAG).assertExists()
        composeTestRule.onNodeWithTag(LOGIN_PASSWORD_TAG).assertExists()
    composeTestRule.onNodeWithTag(LOGIN_BUTTON_TAG).assertExists()
        composeTestRule.onNodeWithTag(LOGIN_NO_ACCOUNT_TITLE_TAG).assertExists()
        composeTestRule.onNodeWithTag(LOGIN_REDIRECT_REGISTER_TAG).assertExists()
    }

    @Test
    fun loginScreen_callsOnLogin_whenLoginButtonClicked() {
        composeTestRule.setContent {
            LoginScreen(
                onRedirectRegister = { /* No-op */ },
                onLogin = { username, password ->
                    onLoginState.value = Pair(username, password)
                }
            )
        }

        composeTestRule.onNodeWithTag(LOGIN_USERNAME_TAG).performTextInput("testuser")
        composeTestRule.onNodeWithTag(LOGIN_PASSWORD_TAG).performTextInput("password123")

        composeTestRule.onNodeWithTag(LOGIN_PASSWORD_TAG).performClick()

        assertEquals(Pair("testuser", "password123"), onLoginState.value)
    }

    @Test
    fun loginScreen_redirectsToRegister_whenLinkClicked() {
        composeTestRule.setContent {
            LoginScreen(
                onRedirectRegister = { onRedirectRegisterState.value = true },
                onLogin = { _, _ -> /* No-op */ }
            )
        }

        composeTestRule.onNodeWithTag(LOGIN_REDIRECT_REGISTER_TAG).performClick()

        assertEquals(true, onRedirectRegisterState.value)
    }
}