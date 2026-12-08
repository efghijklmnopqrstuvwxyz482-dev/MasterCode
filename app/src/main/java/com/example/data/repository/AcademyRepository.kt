package com.example.data.repository

import com.example.domain.model.Bookmark
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.Course
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.CourseProgressSummary
import com.example.domain.model.LevelProgressSummary
import com.example.domain.model.ModuleProgressSummary
import com.example.domain.model.ProgrammingLanguage
import com.example.domain.model.QuizAttemptResult
import com.example.domain.model.SearchResultItem
import com.example.domain.model.UserProgress
import com.example.domain.model.UserSettings
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.flow.StateFlow

interface AcademyRepository {
    val languages: StateFlow<List<ProgrammingLanguage>>
    val courses: StateFlow<List<Course>>
    val userProgress: StateFlow<UserProgress>
    val bookmarks: StateFlow<List<Bookmark>>
    val userSettings: StateFlow<UserSettings>

    suspend fun loadCatalog(): Result<Unit>
    fun getLanguageById(languageId: String): ProgrammingLanguage?
    fun getCourseById(courseId: String): Course?
    fun getCoursesForLanguage(languageId: String): List<Course>
    fun searchCurriculum(query: String): List<SearchResultItem>
    fun calculateCourseProgress(course: Course, progress: UserProgress): CourseProgressSummary
    fun calculateModuleProgress(module: CourseModule, progress: UserProgress): ModuleProgressSummary
    fun calculateLevelProgress(level: CourseLevel, progress: UserProgress): LevelProgressSummary

    suspend fun enrollInCourse(courseId: String): Result<Unit>
    suspend fun toggleBookmark(
        targetId: String,
        targetType: BookmarkTargetType,
        title: String,
        subtitle: String,
        courseId: String,
    ): Boolean

    suspend fun recordLessonOpened(courseId: String, lessonId: String): Result<Unit>
    suspend fun markLessonCompleted(courseId: String, lessonId: String): Result<Unit>
    suspend fun toggleLessonCompleted(courseId: String, lessonId: String): Result<Boolean>
    suspend fun submitQuizAttempt(
        courseId: String,
        lessonId: String,
        selectionsByQuestionId: Map<String, Set<Int>>,
    ): Result<QuizAttemptResult>

    suspend fun setThemePreference(preference: ThemePreference)
    suspend fun updateUserSettings(transform: (UserSettings) -> UserSettings)
}
