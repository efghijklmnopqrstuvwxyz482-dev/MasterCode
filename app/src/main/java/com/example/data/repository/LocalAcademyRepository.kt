package com.example.data.repository

import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.domain.model.Bookmark
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.Course
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.CourseProgressSummary
import com.example.domain.model.LessonHistoryEntry
import com.example.domain.model.LevelProgressSummary
import com.example.domain.model.ModuleProgressSummary
import com.example.domain.model.ProgrammingLanguage
import com.example.domain.model.QuizAttemptResult
import com.example.domain.model.SearchResultItem
import com.example.domain.model.UserProgress
import com.example.domain.model.UserSettings
import com.example.domain.quiz.QuizEvaluator
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * In-memory reactive [AcademyRepository] used for deterministic JVM unit tests
 * and previews without requiring Android context.
 */
class LocalAcademyRepository(
    initialLanguages: List<ProgrammingLanguage> = listOf(KotlinCurriculumCatalog.kotlinLanguage),
    initialCourses: List<Course> = listOf(KotlinCurriculumCatalog.completeKotlinCourse),
    private val clockProvider: () -> Long = { System.currentTimeMillis() },
) : AcademyRepository {

    private val _languages = MutableStateFlow(initialLanguages)
    override val languages: StateFlow<List<ProgrammingLanguage>> = _languages.asStateFlow()

    private val _courses = MutableStateFlow(initialCourses)
    override val courses: StateFlow<List<Course>> = _courses.asStateFlow()

    private val _userProgress = MutableStateFlow(UserProgress())
    override val userProgress: StateFlow<UserProgress> = _userProgress.asStateFlow()

    private val _bookmarks = MutableStateFlow<List<Bookmark>>(emptyList())
    override val bookmarks: StateFlow<List<Bookmark>> = _bookmarks.asStateFlow()

    private val _userSettings = MutableStateFlow(UserSettings())
    override val userSettings: StateFlow<UserSettings> = _userSettings.asStateFlow()

    override suspend fun loadCatalog(): Result<Unit> {
        return if (_courses.value.isEmpty() || _languages.value.isEmpty()) {
            Result.failure(IllegalStateException("Offline curriculum catalog is empty."))
        } else {
            Result.success(Unit)
        }
    }

    override fun getLanguageById(languageId: String): ProgrammingLanguage? {
        return _languages.value.firstOrNull { it.id == languageId }
    }

    override fun getCourseById(courseId: String): Course? {
        return _courses.value.firstOrNull { it.id == courseId }
    }

    override fun getCoursesForLanguage(languageId: String): List<Course> {
        return _courses.value.filter { it.languageId == languageId }
    }

    override fun searchCurriculum(query: String): List<SearchResultItem> {
        return AcademyProgressCalculator.searchCurriculum(
            languages = _languages.value,
            courses = _courses.value,
            query = query,
        )
    }

    override fun calculateCourseProgress(
        course: Course,
        progress: UserProgress,
    ): CourseProgressSummary {
        return AcademyProgressCalculator.calculateCourseProgress(course, progress)
    }

    override fun calculateModuleProgress(
        module: CourseModule,
        progress: UserProgress,
    ): ModuleProgressSummary {
        return AcademyProgressCalculator.calculateModuleProgress(module, progress)
    }

    override fun calculateLevelProgress(
        level: CourseLevel,
        progress: UserProgress,
    ): LevelProgressSummary {
        return AcademyProgressCalculator.calculateLevelProgress(level, progress)
    }

    override suspend fun enrollInCourse(courseId: String): Result<Unit> {
        val courseExists = _courses.value.any { it.id == courseId }
        if (!courseExists) {
            return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        }
        _userProgress.update { current ->
            current.copy(enrolledCourseIds = current.enrolledCourseIds + courseId)
        }
        return Result.success(Unit)
    }

    override suspend fun toggleBookmark(
        targetId: String,
        targetType: BookmarkTargetType,
        title: String,
        subtitle: String,
        courseId: String,
    ): Boolean {
        var added = false
        _bookmarks.update { current ->
            val existing = current.firstOrNull { it.targetId == targetId && it.targetType == targetType }
            if (existing != null) {
                added = false
                current.filterNot { it.id == existing.id }
            } else {
                added = true
                val newBookmark = Bookmark(
                    id = "bm-${targetType.name.lowercase()}-$targetId",
                    targetId = targetId,
                    targetType = targetType,
                    title = title,
                    subtitle = subtitle,
                    courseId = courseId,
                    createdAtEpochMs = clockProvider(),
                )
                listOf(newBookmark) + current
            }
        }
        return added
    }

    override suspend fun recordLessonOpened(courseId: String, lessonId: String): Result<Unit> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        val lessonExists = KotlinCurriculumCatalog.findLesson(course, lessonId) != null
        if (!lessonExists) {
            return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))
        }

        val now = clockProvider()
        _userProgress.update { current ->
            val updatedRecent = (listOf(lessonId) + current.recentLessonIds.filterNot { it == lessonId }).take(10)
            val updatedHistory = (
                listOf(LessonHistoryEntry(lessonId = lessonId, courseId = courseId, openedAtEpochMs = now)) +
                    current.lessonHistory.filterNot { it.lessonId == lessonId }
                ).take(25)
            current.copy(
                lastOpenedLessonByCourse = current.lastOpenedLessonByCourse + (courseId to lessonId),
                recentLessonIds = updatedRecent,
                lessonHistory = updatedHistory,
            )
        }
        return Result.success(Unit)
    }

    override suspend fun markLessonCompleted(courseId: String, lessonId: String): Result<Unit> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        KotlinCurriculumCatalog.findModuleForLesson(course, lessonId)
            ?: return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))

        _userProgress.update { current ->
            val updatedLessons = current.completedLessonIds + lessonId
            val updatedModules = AcademyProgressCalculator.completedModuleIdsForCourses(
                courses = _courses.value,
                completedLessonIds = updatedLessons,
            )
            current.copy(
                enrolledCourseIds = current.enrolledCourseIds + courseId,
                completedLessonIds = updatedLessons,
                completedModuleIds = updatedModules,
            )
        }
        return Result.success(Unit)
    }

    override suspend fun toggleLessonCompleted(courseId: String, lessonId: String): Result<Boolean> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        KotlinCurriculumCatalog.findModuleForLesson(course, lessonId)
            ?: return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))

        var nowCompleted = false
        _userProgress.update { current ->
            val updatedLessons = if (lessonId in current.completedLessonIds) {
                nowCompleted = false
                current.completedLessonIds - lessonId
            } else {
                nowCompleted = true
                current.completedLessonIds + lessonId
            }
            val updatedModules = AcademyProgressCalculator.completedModuleIdsForCourses(
                courses = _courses.value,
                completedLessonIds = updatedLessons,
            )
            current.copy(
                enrolledCourseIds = if (nowCompleted) current.enrolledCourseIds + courseId else current.enrolledCourseIds,
                completedLessonIds = updatedLessons,
                completedModuleIds = updatedModules,
            )
        }
        return Result.success(nowCompleted)
    }

    override suspend fun submitQuizAttempt(
        courseId: String,
        lessonId: String,
        selectionsByQuestionId: Map<String, Set<Int>>,
    ): Result<QuizAttemptResult> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        val lesson = KotlinCurriculumCatalog.findLesson(course, lessonId)
            ?: return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))
        val quiz = lesson.quiz
            ?: return Result.failure(IllegalStateException("No quiz authored for lesson $lessonId"))

        val attempt = QuizEvaluator.evaluateQuiz(
            courseId = courseId,
            quiz = quiz,
            selectionsByQuestionId = selectionsByQuestionId,
            attemptedAtEpochMs = clockProvider(),
        )
        _userProgress.update { current ->
            val updatedAttempts = listOf(attempt) + current.quizAttempts
            val bestScore = updatedAttempts
                .filter { it.lessonId == lessonId }
                .maxOfOrNull { it.percentage } ?: attempt.percentage
            current.copy(
                quizAttempts = updatedAttempts,
                quizScoresByLessonId = current.quizScoresByLessonId + (lessonId to bestScore),
            )
        }
        return Result.success(attempt)
    }

    override suspend fun setThemePreference(preference: ThemePreference) {
        _userSettings.update { it.copy(themePreference = preference) }
    }

    override suspend fun updateUserSettings(transform: (UserSettings) -> UserSettings) {
        _userSettings.update(transform)
    }
}
