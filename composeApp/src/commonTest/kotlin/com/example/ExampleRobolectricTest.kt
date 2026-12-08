package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.repository.LocalAcademyRepository
import com.example.ui.CodeMasterAcademyApp
import com.example.ui.viewmodel.AcademyViewModel
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("CodeMaster Academy", appName)
    }

    @Test
    fun `cuj navigate from splash to home course details syllabus and tabs`() {
        val viewModel = AcademyViewModel(LocalAcademyRepository())
        composeTestRule.setContent {
            CodeMasterAcademyApp(
                viewModel = viewModel,
                splashAutoNavigateDelayMs = 0L,
            )
        }
        composeTestRule.waitForIdle()

        // Splash screen rendered
        composeTestRule.onNodeWithTag("splash_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("splash_enter_button").performClick()
        composeTestRule.waitForIdle()

        // Home Dashboard rendered with Kotlin course card
        composeTestRule.onNodeWithTag("home_dashboard_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("kotlin_course_card").assertIsDisplayed()

        // Navigate to Course Details
        composeTestRule.onNodeWithTag("open_kotlin_details_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("course_details_screen").assertIsDisplayed()

        // Enroll and bookmark from Course Details
        composeTestRule.onNodeWithTag("details_enroll_button").performClick()
        composeTestRule.onNodeWithTag("details_bookmark_button").performClick()
        composeTestRule.waitForIdle()

        // Open Full Syllabus (Course Contents)
        composeTestRule.onNodeWithTag("details_browse_all_levels_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("course_contents_screen").assertIsDisplayed()
        composeTestRule.onNodeWithText("Kotlin Fundamentals").assertIsDisplayed()

        // Filter by Expert tier
        composeTestRule.onNodeWithTag("tier_chip_expert").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Expert-Level Kotlin Engineering").assertIsDisplayed()

        // Back to Home and switch bottom navigation tabs
        composeTestRule.onNodeWithTag("top_bar_back_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("top_bar_back_button").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_tab_languages").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("programming_languages_screen").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_search").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("search_input_field").performTextInput("Coroutines")
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Level 18: Coroutines and Concurrency").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_bookmarks").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("bookmarks_screen").assertIsDisplayed()
        composeTestRule.onNodeWithText("Complete Kotlin Programming Course").assertIsDisplayed()

        // Batch 2 CUJ: Search lesson -> LessonDetails (20 sections) -> QuizScreen -> Settings
        composeTestRule.onNodeWithTag("open_settings_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("settings_close_button").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_tab_search").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("search_clear_button").performClick()
        composeTestRule.onNodeWithTag("search_input_field").performTextInput("Simple Calculator")
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Practical Program: Simple Calculator with when").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("lesson_details_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("lesson_top_complete_button").performClick()
        composeTestRule.onNodeWithTag("lesson_top_quiz_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("quiz_screen").assertIsDisplayed()
    }
}
