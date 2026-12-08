package com.example

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.data.local.AcademyDatabase
import com.example.data.local.SettingsDataStore
import com.example.data.repository.RoomAcademyRepository
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.ReadingFontSize
import com.example.domain.model.UserSettings
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RoomAndDataStoreTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private lateinit var database: AcademyDatabase

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AcademyDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `room and datastore persist completions, bookmarks, quiz scores, and preferences`() = runTest(
        UnconfinedTestDispatcher()
    ) {
        val prefsFile = tempFolder.newFile("test_settings.preferences_pb")
        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = { prefsFile },
        )
        val settingsStore = SettingsDataStore(dataStore)
        val repository = RoomAcademyRepository(
            learningDao = database.learningDao(),
            settingsDataStore = settingsStore,
            scope = backgroundScope,
            clockProvider = { 424242L },
        )

        val courseId = KotlinCurriculumCatalog.KOTLIN_COURSE_ID
        val lesson1 = KotlinCurriculumCatalog.findLesson(
            KotlinCurriculumCatalog.completeKotlinCourse,
            "kt-lesson-001",
        )!!

        // 1. Recording lesson opened updates history without completing
        repository.recordLessonOpened(courseId, lesson1.id)
        val progressAfterOpen = repository.userProgress.first { lesson1.id in it.recentLessonIds }
        assertFalse(lesson1.id in progressAfterOpen.completedLessonIds)
        assertEquals(lesson1.id, progressAfterOpen.lastOpenedLessonByCourse[courseId])

        // 2. Marking completed twice stores single completion row
        repository.markLessonCompleted(courseId, lesson1.id)
        repository.markLessonCompleted(courseId, lesson1.id)
        val progressAfterDone = repository.userProgress.first { lesson1.id in it.completedLessonIds }
        assertEquals(1, progressAfterDone.completedLessonIds.size)

        // 3. Bookmark toggle
        val added = repository.toggleBookmark(
            targetId = lesson1.id,
            targetType = BookmarkTargetType.LESSON,
            title = lesson1.title,
            subtitle = "Module 1",
            courseId = courseId,
        )
        assertTrue(added)
        val savedBookmarks = repository.bookmarks.first { it.isNotEmpty() }
        assertEquals(1, savedBookmarks.size)

        // 4. Quiz submission persistence
        val selections = lesson1.quizQuestions.associate { it.id to it.correctOptionIndices }
        val attemptResult = repository.submitQuizAttempt(courseId, lesson1.id, selections)
        assertTrue(attemptResult.isSuccess)
        val progressWithQuiz = repository.userProgress.first { it.quizAttempts.isNotEmpty() }
        assertEquals(100, progressWithQuiz.quizScoresByLessonId[lesson1.id])

        // 5. DataStore settings persistence
        repository.updateUserSettings {
            UserSettings(
                themePreference = ThemePreference.LIGHT,
                readingFontSize = ReadingFontSize.LARGE,
                showLineNumbersInCode = false,
                autoExpandCodeSections = false,
                instantQuizFeedback = false,
            )
        }
        val updatedSettings = repository.userSettings.first {
            it.themePreference == ThemePreference.LIGHT
        }
        assertEquals(ReadingFontSize.LARGE, updatedSettings.readingFontSize)
        assertFalse(updatedSettings.showLineNumbersInCode)
    }
}
