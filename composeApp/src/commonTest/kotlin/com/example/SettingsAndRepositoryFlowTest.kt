package com.example

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.data.local.SettingsDataStore
import com.example.data.local.dao.LearningDao
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.CourseLastLessonEntity
import com.example.data.local.entity.EnrollmentEntity
import com.example.data.local.entity.LessonCompletionEntity
import com.example.data.local.entity.LessonHistoryEntity
import com.example.data.local.entity.QuizAttemptEntity
import com.example.data.repository.RoomAcademyRepository
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.ReadingFontSize
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsAndRepositoryFlowTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun `settings datastore and room repository reactively persist all batch 2 state`() = runTest(
        UnconfinedTestDispatcher()
    ) {
        val prefsFile = tempFolder.newFile("jvm_settings.preferences_pb")
        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = { prefsFile },
        )
        val settingsDataStore = SettingsDataStore(dataStore)
        val dao = InMemoryLearningDao()
        val repo = RoomAcademyRepository(
            learningDao = dao,
            settingsDataStore = settingsDataStore,
            scope = backgroundScope,
            clockProvider = { 88888L },
        )

        val courseId = KotlinCurriculumCatalog.KOTLIN_COURSE_ID
        val lesson1 = KotlinCurriculumCatalog.findLesson(
            KotlinCurriculumCatalog.completeKotlinCourse,
            "kt-lesson-001",
        )!!

        // Opening lesson does not auto-complete
        repo.recordLessonOpened(courseId, lesson1.id)
        val afterOpen = repo.userProgress.first { lesson1.id in it.recentLessonIds }
        assertFalse(lesson1.id in afterOpen.completedLessonIds)

        // Marking complete twice stays idempotent
        repo.markLessonCompleted(courseId, lesson1.id)
        repo.markLessonCompleted(courseId, lesson1.id)
        val afterComplete = repo.userProgress.first { lesson1.id in it.completedLessonIds }
        assertEquals(1, afterComplete.completedLessonIds.size)

        // Bookmark toggle persists
        assertTrue(
            repo.toggleBookmark(
                targetId = lesson1.id,
                targetType = BookmarkTargetType.LESSON,
                title = lesson1.title,
                subtitle = "Module 1",
                courseId = courseId,
            )
        )
        val savedBookmarks = repo.bookmarks.first { it.isNotEmpty() }
        assertEquals(lesson1.id, savedBookmarks.first().targetId)

        // Quiz submission persists
        val correctMap = lesson1.quizQuestions.associate { it.id to it.correctOptionIndices }
        val quizRes = repo.submitQuizAttempt(courseId, lesson1.id, correctMap)
        assertTrue(quizRes.isSuccess)
        val progressWithQuiz = repo.userProgress.first { it.quizAttempts.isNotEmpty() }
        assertEquals(100, progressWithQuiz.quizScoresByLessonId[lesson1.id])

        // DataStore settings persist through atomic transforms
        repo.setThemePreference(ThemePreference.LIGHT)
        repo.updateUserSettings {
            it.copy(
                readingFontSize = ReadingFontSize.LARGE,
                showLineNumbersInCode = false,
                autoExpandCodeSections = false,
                instantQuizFeedback = false,
            )
        }
        val persistedSettings = repo.userSettings.first {
            it.themePreference == ThemePreference.LIGHT &&
                it.readingFontSize == ReadingFontSize.LARGE &&
                !it.showLineNumbersInCode
        }
        assertFalse(persistedSettings.autoExpandCodeSections)
        assertFalse(persistedSettings.instantQuizFeedback)
    }

    private class InMemoryLearningDao : LearningDao {
        private val enrollments = MutableStateFlow<List<EnrollmentEntity>>(emptyList())
        private val completions = MutableStateFlow<List<LessonCompletionEntity>>(emptyList())
        private val bookmarks = MutableStateFlow<List<BookmarkEntity>>(emptyList())
        private val attempts = MutableStateFlow<List<QuizAttemptEntity>>(emptyList())
        private val history = MutableStateFlow<List<LessonHistoryEntity>>(emptyList())
        private val lastLessons = MutableStateFlow<List<CourseLastLessonEntity>>(emptyList())

        override fun observeEnrollments(): Flow<List<EnrollmentEntity>> = enrollments
        override suspend fun insertEnrollment(entity: EnrollmentEntity) {
            if (enrollments.value.none { it.courseId == entity.courseId }) {
                enrollments.value = enrollments.value + entity
            }
        }

        override fun observeCompletedLessons(): Flow<List<LessonCompletionEntity>> = completions
        override suspend fun insertLessonCompletion(entity: LessonCompletionEntity) {
            if (completions.value.none { it.lessonId == entity.lessonId }) {
                completions.value = completions.value + entity
            }
        }

        override suspend fun deleteLessonCompletion(lessonId: String) {
            completions.value = completions.value.filterNot { it.lessonId == lessonId }
        }

        override suspend fun isLessonCompleted(lessonId: String): Boolean {
            return completions.value.any { it.lessonId == lessonId }
        }

        override fun observeBookmarks(): Flow<List<BookmarkEntity>> =
            bookmarks.map { list -> list.sortedByDescending { it.createdAtEpochMs } }

        override suspend fun findBookmark(targetId: String, targetType: String): BookmarkEntity? {
            return bookmarks.value.firstOrNull { it.targetId == targetId && it.targetType == targetType }
        }

        override suspend fun insertBookmark(entity: BookmarkEntity) {
            bookmarks.value = bookmarks.value.filterNot { it.id == entity.id } + entity
        }

        override suspend fun deleteBookmarkById(bookmarkId: String) {
            bookmarks.value = bookmarks.value.filterNot { it.id == bookmarkId }
        }

        override fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>> =
            attempts.map { list -> list.sortedByDescending { it.attemptedAtEpochMs } }

        override suspend fun insertQuizAttempt(entity: QuizAttemptEntity) {
            attempts.value = attempts.value.filterNot { it.id == entity.id } + entity
        }

        override fun observeLessonHistory(): Flow<List<LessonHistoryEntity>> =
            history.map { list -> list.sortedByDescending { it.openedAtEpochMs } }

        override suspend fun upsertLessonHistory(entity: LessonHistoryEntity) {
            history.value = history.value.filterNot { it.lessonId == entity.lessonId } + entity
        }

        override fun observeCourseLastLessons(): Flow<List<CourseLastLessonEntity>> = lastLessons
        override suspend fun upsertCourseLastLesson(entity: CourseLastLessonEntity) {
            lastLessons.value = lastLessons.value.filterNot { it.courseId == entity.courseId } + entity
        }
    }
}
