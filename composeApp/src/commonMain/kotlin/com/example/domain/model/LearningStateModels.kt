package com.example.domain.model

import com.example.ui.theme.ThemePreference

enum class BookmarkTargetType {
    COURSE,
    LEVEL,
    MODULE,
    LESSON,
}

enum class LessonProgressStatus(val label: String) {
    NOT_STARTED("Not Started"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
}

enum class ReadingFontSize(val label: String, val scaleMultiplier: Float) {
    SMALL("Compact", 0.92f),
    MEDIUM("Standard", 1.0f),
    LARGE("Large", 1.15f),
}

data class Bookmark(
    val id: String,
    val targetId: String,
    val targetType: BookmarkTargetType,
    val title: String,
    val subtitle: String,
    val courseId: String,
    val createdAtEpochMs: Long,
)

data class LessonHistoryEntry(
    val lessonId: String,
    val courseId: String,
    val openedAtEpochMs: Long,
)

data class QuizAttemptResult(
    val id: String,
    val courseId: String,
    val lessonId: String,
    val quizId: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val incorrectAnswers: Int,
    val percentage: Int,
    val passingPercentage: Int,
    val passed: Boolean,
    val attemptedAtEpochMs: Long,
)

data class UserProgress(
    val enrolledCourseIds: Set<String> = emptySet(),
    val completedLessonIds: Set<String> = emptySet(),
    val completedModuleIds: Set<String> = emptySet(),
    val lastOpenedLessonByCourse: Map<String, String> = emptyMap(),
    val recentLessonIds: List<String> = emptyList(),
    val lessonHistory: List<LessonHistoryEntry> = emptyList(),
    val quizScoresByLessonId: Map<String, Int> = emptyMap(),
    val quizAttempts: List<QuizAttemptResult> = emptyList(),
    val streakDays: Int = 0,
    val lastActiveDateIso: String? = null,
)

data class ModuleProgressSummary(
    val moduleId: String,
    val completedLessons: Int,
    val totalLessons: Int,
    val progressFraction: Float,
    val status: LessonProgressStatus,
) {
    val progressPercent: Int
        get() = (progressFraction * 100f).toInt().coerceIn(0, 100)
}

data class LevelProgressSummary(
    val levelId: String,
    val completedLessons: Int,
    val totalLessons: Int,
    val progressFraction: Float,
) {
    val progressPercent: Int
        get() = (progressFraction * 100f).toInt().coerceIn(0, 100)
}

data class CourseProgressSummary(
    val courseId: String,
    val isEnrolled: Boolean,
    val completedLessons: Int,
    val totalLessons: Int,
    val completedModules: Int,
    val totalModules: Int,
    val completedLevels: Int,
    val totalLevels: Int,
    val progressFraction: Float,
    val lastOpenedLessonId: String?,
) {
    val progressPercent: Int
        get() = (progressFraction * 100f).toInt().coerceIn(0, 100)
}

data class UserSettings(
    val themePreference: ThemePreference = ThemePreference.DARK,
    val readingFontSize: ReadingFontSize = ReadingFontSize.MEDIUM,
    val offlineFirstMode: Boolean = true,
    val showLineNumbersInCode: Boolean = true,
    val autoExpandCodeSections: Boolean = true,
    val instantQuizFeedback: Boolean = true,
)

enum class SearchResultType {
    LANGUAGE,
    COURSE,
    LEVEL,
    MODULE,
    LESSON,
}

data class SearchResultItem(
    val id: String,
    val type: SearchResultType,
    val title: String,
    val subtitle: String,
    val badge: String,
    val courseId: String,
    val levelId: String? = null,
    val moduleId: String? = null,
    val lessonId: String? = null,
)
