package com.example.data.repository

import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.data.local.SettingsDataStore
import com.example.data.local.dao.LearningDao
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.CourseLastLessonEntity
import com.example.data.local.entity.EnrollmentEntity
import com.example.data.local.entity.LessonCompletionEntity
import com.example.data.local.entity.LessonHistoryEntity
import com.example.data.local.entity.QuizAttemptEntity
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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Production offline-first repository backed by Room ([LearningDao]) and DataStore ([SettingsDataStore]).
 */
class RoomAcademyRepository(
    private val learningDao: LearningDao,
    private val settingsDataStore: SettingsDataStore,
    initialLanguages: List<ProgrammingLanguage> = listOf(KotlinCurriculumCatalog.kotlinLanguage),
    initialCourses: List<Course> = listOf(KotlinCurriculumCatalog.completeKotlinCourse),
    scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
    private val clockProvider: () -> Long = { System.currentTimeMillis() },
) : AcademyRepository {

    private val _languages = MutableStateFlow(initialLanguages)
    override val languages: StateFlow<List<ProgrammingLanguage>> = _languages.asStateFlow()

    private val _courses = MutableStateFlow(initialCourses)
    override val courses: StateFlow<List<Course>> = _courses.asStateFlow()

    private val coreProgressFlow = combine(
        learningDao.observeEnrollments(),
        learningDao.observeCompletedLessons(),
        learningDao.observeCourseLastLessons(),
    ) { enrollments, completions, lastLessons ->
        Triple(enrollments, completions, lastLessons)
    }

    private val activityFlow = combine(
        learningDao.observeLessonHistory(),
        learningDao.observeQuizAttempts(),
    ) { history, attempts ->
        history to attempts
    }

    override val userProgress: StateFlow<UserProgress> = combine(
        coreProgressFlow,
        activityFlow,
    ) { (enrollments, completions, lastLessons), (history, attempts) ->
        val completedLessonIds = completions.map { it.lessonId }.toSet()
        val completedModuleIds = AcademyProgressCalculator.completedModuleIdsForCourses(
            courses = _courses.value,
            completedLessonIds = completedLessonIds,
        )
        val mappedHistory = history.map {
            LessonHistoryEntry(
                lessonId = it.lessonId,
                courseId = it.courseId,
                openedAtEpochMs = it.openedAtEpochMs,
            )
        }
        val mappedAttempts = attempts.map {
            QuizAttemptResult(
                id = it.id,
                courseId = it.courseId,
                lessonId = it.lessonId,
                quizId = it.quizId,
                totalQuestions = it.totalQuestions,
                correctAnswers = it.correctAnswers,
                incorrectAnswers = it.incorrectAnswers,
                percentage = it.percentage,
                passingPercentage = it.passingPercentage,
                passed = it.passed,
                attemptedAtEpochMs = it.attemptedAtEpochMs,
            )
        }
        val bestScores = mappedAttempts
            .groupBy { it.lessonId }
            .mapValues { (_, items) -> items.maxOf { it.percentage } }

        UserProgress(
            enrolledCourseIds = enrollments.map { it.courseId }.toSet(),
            completedLessonIds = completedLessonIds,
            completedModuleIds = completedModuleIds,
            lastOpenedLessonByCourse = lastLessons.associate { it.courseId to it.lessonId },
            recentLessonIds = mappedHistory.take(10).map { it.lessonId },
            lessonHistory = mappedHistory.take(25),
            quizScoresByLessonId = bestScores,
            quizAttempts = mappedAttempts,
        )
    }.stateIn(
        scope = scope,
        started = SharingStarted.Eagerly,
        initialValue = UserProgress(),
    )

    override val bookmarks: StateFlow<List<Bookmark>> = learningDao.observeBookmarks()
        .map { entities ->
            entities.map { entity ->
                val targetType = runCatching {
                    BookmarkTargetType.valueOf(entity.targetType)
                }.getOrDefault(BookmarkTargetType.LESSON)
                Bookmark(
                    id = entity.id,
                    targetId = entity.targetId,
                    targetType = targetType,
                    title = entity.title,
                    subtitle = entity.subtitle,
                    courseId = entity.courseId,
                    createdAtEpochMs = entity.createdAtEpochMs,
                )
            }
        }
        .stateIn(
            scope = scope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList(),
        )

    override val userSettings: StateFlow<UserSettings> = settingsDataStore.settingsFlow
        .stateIn(
            scope = scope,
            started = SharingStarted.Eagerly,
            initialValue = UserSettings(),
        )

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
        if (_courses.value.none { it.id == courseId }) {
            return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        }
        learningDao.insertEnrollment(
            EnrollmentEntity(
                courseId = courseId,
                enrolledAtEpochMs = clockProvider(),
            )
        )
        return Result.success(Unit)
    }

    override suspend fun toggleBookmark(
        targetId: String,
        targetType: BookmarkTargetType,
        title: String,
        subtitle: String,
        courseId: String,
    ): Boolean {
        val existing = learningDao.findBookmark(targetId, targetType.name)
        return if (existing != null) {
            learningDao.deleteBookmarkById(existing.id)
            false
        } else {
            learningDao.insertBookmark(
                BookmarkEntity(
                    id = "bm-${targetType.name.lowercase()}-$targetId",
                    targetId = targetId,
                    targetType = targetType.name,
                    title = title,
                    subtitle = subtitle,
                    courseId = courseId,
                    createdAtEpochMs = clockProvider(),
                )
            )
            true
        }
    }

    override suspend fun recordLessonOpened(courseId: String, lessonId: String): Result<Unit> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        if (KotlinCurriculumCatalog.findLesson(course, lessonId) == null) {
            return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))
        }
        val now = clockProvider()
        learningDao.upsertLessonHistory(
            LessonHistoryEntity(
                lessonId = lessonId,
                courseId = courseId,
                openedAtEpochMs = now,
            )
        )
        learningDao.upsertCourseLastLesson(
            CourseLastLessonEntity(
                courseId = courseId,
                lessonId = lessonId,
                updatedAtEpochMs = now,
            )
        )
        return Result.success(Unit)
    }

    override suspend fun markLessonCompleted(courseId: String, lessonId: String): Result<Unit> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        if (KotlinCurriculumCatalog.findModuleForLesson(course, lessonId) == null) {
            return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))
        }
        val now = clockProvider()
        learningDao.insertEnrollment(EnrollmentEntity(courseId = courseId, enrolledAtEpochMs = now))
        learningDao.insertLessonCompletion(
            LessonCompletionEntity(
                lessonId = lessonId,
                courseId = courseId,
                completedAtEpochMs = now,
            )
        )
        return Result.success(Unit)
    }

    override suspend fun toggleLessonCompleted(courseId: String, lessonId: String): Result<Boolean> {
        val course = getCourseById(courseId)
            ?: return Result.failure(IllegalArgumentException("Unknown course id: $courseId"))
        if (KotlinCurriculumCatalog.findModuleForLesson(course, lessonId) == null) {
            return Result.failure(IllegalArgumentException("Unknown lesson id: $lessonId"))
        }
        return if (learningDao.isLessonCompleted(lessonId)) {
            learningDao.deleteLessonCompletion(lessonId)
            Result.success(false)
        } else {
            val now = clockProvider()
            learningDao.insertEnrollment(EnrollmentEntity(courseId = courseId, enrolledAtEpochMs = now))
            learningDao.insertLessonCompletion(
                LessonCompletionEntity(
                    lessonId = lessonId,
                    courseId = courseId,
                    completedAtEpochMs = now,
                )
            )
            Result.success(true)
        }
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
        learningDao.insertQuizAttempt(
            QuizAttemptEntity(
                id = attempt.id,
                courseId = attempt.courseId,
                lessonId = attempt.lessonId,
                quizId = attempt.quizId,
                totalQuestions = attempt.totalQuestions,
                correctAnswers = attempt.correctAnswers,
                incorrectAnswers = attempt.incorrectAnswers,
                percentage = attempt.percentage,
                passingPercentage = attempt.passingPercentage,
                passed = attempt.passed,
                attemptedAtEpochMs = attempt.attemptedAtEpochMs,
            )
        )
        return Result.success(attempt)
    }

    override suspend fun setThemePreference(preference: ThemePreference) {
        settingsDataStore.setThemePreference(preference)
    }

    override suspend fun updateUserSettings(transform: (UserSettings) -> UserSettings) {
        settingsDataStore.updateSettings(transform)
    }
}
