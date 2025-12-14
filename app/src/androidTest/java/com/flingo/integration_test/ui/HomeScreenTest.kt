package com.flingo.integration_test.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.flingo.integration_test.MainActivity
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun login() {
        // Perform login first
        composeTestRule.onNodeWithTag("username_field")
            .performTextInput("admin")
        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("12345")
        composeTestRule.onNodeWithTag("login_button").performClick()

        // Wait for navigation to home screen
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithText("Video Library").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun homeScreen_displaysTitle() {
        composeTestRule.onNodeWithText("Video Library")
            .assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysVideoCards() {
        // Wait for videos to load
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("video_card_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Check that at least one video card is displayed
        composeTestRule.onNodeWithTag("video_card_1")
            .assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysVideoTitles() {
        // Wait for videos to load - wait for card first
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("video_card_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Wait a bit more for content to render
        composeTestRule.waitForIdle()
        
        // Check that video titles are displayed - look for the full title
        composeTestRule.waitUntil(timeoutMillis = 3000) {
            composeTestRule.onAllNodesWithText("Big Buck Bunny - Episode 1", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Big Buck Bunny - Episode 1", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysVideoDescriptions() {
        // Wait for videos to load - wait for card first, then check description
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("video_card_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Wait a bit more for content to render
        composeTestRule.waitForIdle()
        
        // Check that video descriptions are displayed by looking for description text
        // The description contains "A large and lovable rabbit"
        composeTestRule.onNodeWithText("A large and lovable rabbit", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun homeScreen_clickVideoCard_navigatesToPlayer() {
        // Wait for videos to load
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("video_card_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Click on first video card
        composeTestRule.onNodeWithTag("video_card_1")
            .performClick()

        // Wait for navigation
        composeTestRule.waitForIdle()

        // Verify we're on video player screen (check for "Video Player" title)
        composeTestRule.waitUntil(timeoutMillis = 3000) {
            composeTestRule.onAllNodesWithText("Video Player").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Video Player")
            .assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysMultipleVideoCards() {
        // Wait for videos to load
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("video_card_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Check that multiple video cards are displayed
        composeTestRule.onNodeWithTag("video_card_1").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_card_2").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_card_3").assertIsDisplayed()
    }
}

