package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Centralized route definitions for CodeMaster Academy.
 *
 * Batch 1 + Batch 2 implement: Splash, Home, Languages, Search, Bookmarks,
 * CourseDetails, CourseContents, ModuleDetails, LessonDetails, and QuizScreen.
 */
object AppRoutes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val LANGUAGES = "languages"
    const val SEARCH = "search"
    const val BOOKMARKS = "bookmarks"
    const val COURSE_DETAILS = "course_details/{courseId}"
    const val COURSE_CONTENTS = "course_contents/{courseId}?focusLevelId={focusLevelId}"
    const val MODULE_DETAILS = "module_details/{courseId}/{moduleId}"
    const val LESSON_DETAILS = "lesson_details/{courseId}/{lessonId}"
    const val QUIZ_SCREEN = "quiz/{courseId}/{lessonId}"

    fun courseDetails(courseId: String): String = "course_details/$courseId"

    fun courseContents(courseId: String, focusLevelId: String? = null): String {
        return if (focusLevelId.isNullOrBlank()) {
            "course_contents/$courseId"
        } else {
            "course_contents/$courseId?focusLevelId=$focusLevelId"
        }
    }

    fun moduleDetails(courseId: String, moduleId: String): String =
        "module_details/$courseId/$moduleId"

    fun lessonDetails(courseId: String, lessonId: String): String =
        "lesson_details/$courseId/$lessonId"

    fun quiz(courseId: String, lessonId: String): String =
        "quiz/$courseId/$lessonId"
}

enum class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
) {
    HOME(
        route = AppRoutes.HOME,
        label = "Home",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_tab_home",
    ),
    LANGUAGES(
        route = AppRoutes.LANGUAGES,
        label = "Languages",
        selectedIcon = Icons.Filled.Code,
        unselectedIcon = Icons.Outlined.Code,
        testTag = "nav_tab_languages",
    ),
    SEARCH(
        route = AppRoutes.SEARCH,
        label = "Search",
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_tab_search",
    ),
    BOOKMARKS(
        route = AppRoutes.BOOKMARKS,
        label = "Bookmarks",
        selectedIcon = Icons.Filled.Bookmarks,
        unselectedIcon = Icons.Outlined.Bookmarks,
        testTag = "nav_tab_bookmarks",
    ),
}
