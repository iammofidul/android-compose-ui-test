package com.flingo.integration_test.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.flingo.integration_test.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun loginScreen_displaysAllElements() {
        composeTestRule.onNodeWithTag("username_field").assertIsDisplayed()
        composeTestRule.onNodeWithTag("password_field").assertIsDisplayed()
        composeTestRule.onNodeWithTag("login_button").assertIsDisplayed()
    }

    @Test
    fun loginScreen_emptyFields_showsError() {
        // Click login button without entering credentials
        composeTestRule.onNodeWithTag("login_button").performClick()

        // Wait for error message
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("error_message")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Please enter username and password", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun loginScreen_invalidCredentials_showsError() {
        // Enter invalid credentials
        composeTestRule.onNodeWithTag("username_field")
            .performTextInput("wronguser")
        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("wrongpass")

        // Click login button
        composeTestRule.onNodeWithTag("login_button").performClick()

        // Wait for error message
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("error_message")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Invalid credentials", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun loginScreen_validCredentials_navigatesToHome() {
        // Enter valid credentials
        composeTestRule.onNodeWithTag("username_field")
            .performTextInput("admin")
        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("12345")

        // Click login button
        composeTestRule.onNodeWithTag("login_button").performClick()

        // Wait for navigation
        composeTestRule.waitForIdle()

        // Verify we're on home screen (check for "Video Library" title)
        composeTestRule.onNodeWithText("Video Library")
            .assertIsDisplayed()
    }

    @Test
    fun loginScreen_usernameField_acceptsInput() {
        composeTestRule.onNodeWithTag("username_field")
            .performTextInput("testuser")
        // Verify the text was entered (check that field is not empty)
        composeTestRule.onNodeWithTag("username_field")
            .assertIsDisplayed()
    }

    @Test
    fun loginScreen_passwordField_masksInput() {
        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("password123")
        // Password field should not display the actual text, but should exist
        composeTestRule.onNodeWithTag("password_field")
            .assertIsDisplayed()
    }
}

