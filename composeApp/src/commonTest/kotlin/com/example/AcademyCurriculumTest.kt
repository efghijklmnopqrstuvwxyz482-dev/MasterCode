package com.example

import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.data.repository.LocalAcademyRepository
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.Course
import com.example.domain.model.CourseLesson
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.LessonProgressStatus
import com.example.domain.model.LessonQuiz
import com.example.domain.model.LessonSectionType
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionType
import com.example.domain.model.ReadingFontSize
import com.example.domain.model.SearchResultType
import com.example.domain.model.UserProgress
import com.example.domain.quiz.QuizEvaluator
import com.example.ui.navigation.AppRoutes
import com.example.ui.theme.ThemePreference
import com.example.ui.viewmodel.AcademyViewModel
import com.example.ui.viewmodel.CurriculumUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AcademyCurriculumTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `kotlin catalog contains all 46 levels with levels 1 through 14 active and 15 through 46 outlined`() {
        val course = KotlinCurriculumCatalog.completeKotlinCourse
        val levels = course.levels

        assertEquals(46, levels.size)
        assertEquals(46, course.totalLevels)
        assertEquals(365, course.totalLessons) // 262 + 103 new in L11..14

        val uniqueLevelIds = levels.map { it.id }.toSet()
        assertEquals(46, uniqueLevelIds.size)

        levels.forEachIndexed { index, level ->
            val num = index + 1
            assertEquals(num, level.levelNumber)
            if (num in 1..14) {
                assertEquals(ContentAvailabilityStatus.ACTIVE, level.status)
                assertTrue(level.hasPublishedLessonContent)
                assertTrue(level.authoredLessons.isNotEmpty())
            } else {
                assertEquals(ContentAvailabilityStatus.CATALOG_OUTLINED, level.status)
                assertFalse(level.hasPublishedLessonContent)
                assertTrue(level.authoredLessons.isEmpty())
            }
        }
    }

    @Test
    fun `levels 1 through 10 contain exact module, lesson, quiz counts, and required practical projects`() {
        val course = KotlinCurriculumCatalog.completeKotlinCourse
        val level1 = course.levels[0]
        val level2 = course.levels[1]
        val level3 = course.levels[2]
        val level4 = course.levels[3]
        val level5 = course.levels[4]
        val level6 = course.levels[5]
        val level7 = course.levels[6]
        val level8 = course.levels[7]
        val level9 = course.levels[8]
        val level10 = course.levels[9]

        val level11 = course.levels[10]
        val level12 = course.levels[11]
        val level13 = course.levels[12]
        val level14 = course.levels[13]
        val level15 = course.levels[14]
        val level16 = course.levels[15]
        val level17 = course.levels[16]
        val level18 = course.levels[17]

        assertEquals(10, level1.modules.size)
        assertEquals(20, level1.authoredLessons.size)

        assertEquals(20, level2.modules.size)
        assertEquals(23, level2.authoredLessons.size)

        assertEquals(15, level3.modules.size)
        assertEquals(15, level3.authoredLessons.size)

        assertEquals(15, level4.modules.size)
        assertEquals(15, level4.authoredLessons.size)

        assertEquals(25, level5.modules.size)
        assertEquals(25, level5.authoredLessons.size)

        assertEquals(32, level6.modules.size)
        assertEquals(32, level6.authoredLessons.size)

        assertEquals(26, level7.modules.size)
        assertEquals(26, level7.authoredLessons.size)

        assertEquals(30, level8.modules.size)
        assertEquals(30, level8.authoredLessons.size)

        assertEquals(46, level9.modules.size)
        assertEquals(46, level9.authoredLessons.size)

        assertEquals(30, level10.modules.size)
        assertEquals(30, level10.authoredLessons.size)

        assertEquals(5, level11.modules.size)
        assertEquals(25, level11.authoredLessons.size)

        assertEquals(5, level12.modules.size)
        assertEquals(28, level12.authoredLessons.size)

        assertEquals(5, level13.modules.size)
        assertEquals(25, level13.authoredLessons.size)

        assertEquals(5, level14.modules.size)
        assertEquals(25, level14.authoredLessons.size)

        assertEquals(5, level15.modules.size)
        assertEquals(25, level15.authoredLessons.size)

        assertEquals(5, level16.modules.size)
        assertEquals(25, level16.authoredLessons.size)

        assertEquals(5, level17.modules.size)
        assertEquals(30, level17.authoredLessons.size)

        assertEquals(5, level18.modules.size)
        assertEquals(25, level18.authoredLessons.size)

        val level19 = course.levels[18]
        val level20 = course.levels[19]
        val level21 = course.levels[20]
        val level22 = course.levels[21]

        assertEquals(10, level1.modules.size)
        assertEquals(20, level1.authoredLessons.size)

        assertEquals(20, level2.modules.size)
        assertEquals(23, level2.authoredLessons.size)

        assertEquals(15, level3.modules.size)
        assertEquals(15, level3.authoredLessons.size)

        assertEquals(15, level4.modules.size)
        assertEquals(15, level4.authoredLessons.size)

        assertEquals(25, level5.modules.size)
        assertEquals(25, level5.authoredLessons.size)

        assertEquals(32, level6.modules.size)
        assertEquals(32, level6.authoredLessons.size)

        assertEquals(26, level7.modules.size)
        assertEquals(26, level7.authoredLessons.size)

        assertEquals(30, level8.modules.size)
        assertEquals(30, level8.authoredLessons.size)

        assertEquals(46, level9.modules.size)
        assertEquals(46, level9.authoredLessons.size)

        assertEquals(30, level10.modules.size)
        assertEquals(30, level10.authoredLessons.size)

        assertEquals(5, level11.modules.size)
        assertEquals(25, level11.authoredLessons.size)

        assertEquals(5, level12.modules.size)
        assertEquals(28, level12.authoredLessons.size)

        assertEquals(5, level13.modules.size)
        assertEquals(25, level13.authoredLessons.size)

        assertEquals(5, level14.modules.size)
        assertEquals(25, level14.authoredLessons.size)

        assertEquals(5, level15.modules.size)
        assertEquals(25, level15.authoredLessons.size)

        assertEquals(5, level16.modules.size)
        assertEquals(25, level16.authoredLessons.size)

        assertEquals(5, level17.modules.size)
        assertEquals(30, level17.authoredLessons.size)

        assertEquals(5, level18.modules.size)
        assertEquals(25, level18.authoredLessons.size)

        assertEquals(5, level19.modules.size)
        assertEquals(25, level19.authoredLessons.size)

        assertEquals(5, level20.modules.size)
        assertEquals(25, level20.authoredLessons.size)

        assertEquals(5, level21.modules.size)
        assertEquals(25, level21.authoredLessons.size)

        assertEquals(5, level22.modules.size)
        assertEquals(25, level22.authoredLessons.size)

        val level23 = course.levels[22]
        val level24 = course.levels[23]
        val level25 = course.levels[24]
        val level26 = course.levels[25]

        assertEquals(5, level23.modules.size)
        assertEquals(25, level23.authoredLessons.size)

        assertEquals(5, level24.modules.size)
        assertEquals(25, level24.authoredLessons.size)

        assertEquals(5, level25.modules.size)
        assertEquals(30, level25.authoredLessons.size)

        assertEquals(5, level26.modules.size)
        assertEquals(25, level26.authoredLessons.size)

        // Ensure unique lesson IDs, complete 20-section structure, and quizzes across all 675 lessons
        val allAuthored = course.authoredLessons
        assertEquals(675, allAuthored.map { it.id }.toSet().size)
        assertEquals(13500, allAuthored.sumOf { it.sections.size })
        assertEquals(3375, allAuthored.sumOf { it.quizQuestions.size })

        val expectedSectionTypes = LessonSectionType.entries
        allAuthored.forEach { lesson ->
            assertTrue("Missing 20 sections in ${lesson.id}", lesson.sections.size == 20)
            assertEquals(expectedSectionTypes, lesson.sections.map { it.type })
            assertTrue("Quiz missing in ${lesson.id}", lesson.hasQuiz)
            assertTrue("Empty objectives in ${lesson.id}", lesson.learningObjectives.isNotEmpty())
            assertTrue("Empty code examples in ${lesson.id}", lesson.codeExamples.isNotEmpty())
        }

        // All authored levels (Levels 3-26) must each have >= 5 quiz questions per lesson
        course.levels.subList(2, 26)
            .flatMap { it.authoredLessons }
            .forEach { lesson ->
                assertTrue(
                    "Expected at least 5 quiz questions in ${lesson.id}, found ${lesson.quizQuestions.size}",
                    lesson.quizQuestions.size >= 5,
                )
            }

        // Verify all 10 required practical programs in Level 2 exist in lesson titles
        val level2TitlesJoined = level2.authoredLessons.joinToString(" | ") { it.title }
        listOf(
            "Simple Calculator",
            "Even/Odd",
            "Positive/Negative",
            "Grade Calculator",
            "Multiplication Table",
            "Number Guessing",
            "Factorial",
            "Prime Number",
            "Billing Calculation",
            "Student Result System",
        ).forEach { topic ->
            assertTrue("Missing Level 2 program: $topic", level2TitlesJoined.contains(topic, ignoreCase = true))
        }

        // Verify key Batch 3 coverage across Levels 3-6
        val level3Text = level3.authoredLessons.joinToString(" | ") { "${it.title} ${it.shortDescription}" }
        listOf("if", "when", "Login Validation", "Electricity Bill", "ATM Withdrawal").forEach { topic ->
            assertTrue("Missing Level 3 coverage: $topic", level3Text.contains(topic, ignoreCase = true))
        }

        val level4Text = level4.authoredLessons.joinToString(" | ") { "${it.title} ${it.shortDescription}" }
        listOf("for", "while", "do-while", "Nested", "Fibonacci", "Palindrome").forEach { topic ->
            assertTrue("Missing Level 4 coverage: $topic", level4Text.contains(topic, ignoreCase = true))
        }

        val level5Text = level5.authoredLessons.joinToString(" | ") {
            "${it.title} ${it.shortDescription} ${it.codeExamples.joinToString { ex -> ex.sourceCode }}"
        }
        listOf("() -> Unit", "() -> String", "(Int) -> Int", "(Int, Int) -> Int", "(String) -> Boolean").forEach { fnType ->
            assertTrue("Missing Level 5 function type: $fnType", level5Text.contains(fnType))
        }

        val level6Text = level6.authoredLessons.joinToString(" | ") { "${it.title} ${it.shortDescription}" }
        listOf("Encapsulation", "Inheritance", "Polymorphism", "Abstraction", "Bank Account", "Student Management").forEach { topic ->
            assertTrue("Missing Level 6 OOP coverage: $topic", level6Text.contains(topic, ignoreCase = true))
        }

        // Verify key Batch 4 coverage across Levels 7-10
        val level7Text = level7.authoredLessons.joinToString(" | ") {
            "${it.title} ${it.shortDescription} ${it.codeExamples.joinToString { ex -> "${ex.title} ${ex.sourceCode}" }} ${it.sections.joinToString { s -> s.body }}"
        }
        listOf(
            "primary constructor",
            "init",
            "companion object",
            "data class",
            "enum class",
            "object",
            "Student Management",
            "Bank Account",
            "Shopping Cart",
            "User Profile",
            "Lazy Configuration",
        ).forEach { topic ->
            assertTrue("Missing Level 7 coverage: $topic", level7Text.contains(topic, ignoreCase = true))
        }

        val level8Text = level8.authoredLessons.joinToString(" | ") {
            "${it.title} ${it.shortDescription} ${it.codeExamples.joinToString { ex -> "${ex.title} ${ex.sourceCode}" }} ${it.sections.joinToString { s -> s.body }}"
        }
        listOf(
            "inheritance",
            "abstract class",
            "interface",
            "sealed class",
            "sealed interface",
            "delegation",
            "Employee Payroll",
            "Payment Gateway",
            "Notification Service",
            "Plugin Architecture",
        ).forEach { topic ->
            assertTrue("Missing Level 8 coverage: $topic", level8Text.contains(topic, ignoreCase = true))
        }

        val level9Text = level9.authoredLessons.joinToString(" | ") {
            "${it.title} ${it.shortDescription} ${it.codeExamples.joinToString { ex -> "${ex.title} ${ex.sourceCode}" }} ${it.sections.joinToString { s -> s.body }}"
        }
        listOf(
            "List",
            "Set",
            "Map",
            "Sequence",
            "ArrayDeque",
            "LinkedList",
            "Binary Search",
            "Quick Sort",
            "Merge Sort",
            "Dijkstra",
            "LRU Cache",
            "Trie",
            "O(1)",
            "O(log n)",
        ).forEach { topic ->
            assertTrue("Missing Level 9 coverage: $topic", level9Text.contains(topic, ignoreCase = true))
        }

        val level10Text = level10.authoredLessons.joinToString(" | ") {
            "${it.title} ${it.shortDescription} ${it.codeExamples.joinToString { ex -> "${ex.title} ${ex.sourceCode}" }} ${it.sections.joinToString { s -> s.body }}"
        }
        listOf(
            "null",
            "safe call",
            "Elvis",
            "!!",
            "smart cast",
            "Unit",
            "Nothing",
            "Any",
            "Safe API Response",
            "Safe User Profile",
        ).forEach { topic ->
            assertTrue("Missing Level 10 coverage: $topic", level10Text.contains(topic, ignoreCase = true))
        }
    }

    @Test
    fun `previous and next lesson links stay valid and consistent across authored levels`() {
        val course = KotlinCurriculumCatalog.completeKotlinCourse

        // Levels 1-2 link within each module
        course.levels.take(2).flatMap { it.modules }.forEach { module ->
            val lessons = module.authoredLessons
            assertTrue(lessons.isNotEmpty())
            assertNull(lessons.first().previousLessonId)
            assertNull(lessons.last().nextLessonId)
            for (i in lessons.indices) {
                if (i > 0) assertEquals(lessons[i - 1].id, lessons[i].previousLessonId)
                if (i < lessons.lastIndex) assertEquals(lessons[i + 1].id, lessons[i].nextLessonId)
            }
        }

        // Levels 3-6 form one continuous bidirectional chain (kt-lesson-044..kt-lesson-130)
        val batch3Lessons = course.levels.drop(2).take(4).flatMap { it.authoredLessons }
        assertEquals(87, batch3Lessons.size)
        assertNull(batch3Lessons.first().previousLessonId)
        assertNull(batch3Lessons.last().nextLessonId)
        for (i in batch3Lessons.indices) {
            if (i > 0) assertEquals(batch3Lessons[i - 1].id, batch3Lessons[i].previousLessonId)
            if (i < batch3Lessons.lastIndex) assertEquals(batch3Lessons[i + 1].id, batch3Lessons[i].nextLessonId)
        }

        // Levels 7-10 form one continuous bidirectional chain (kt-lesson-131..kt-lesson-262)
        val batch4Lessons = course.levels.drop(6).take(4).flatMap { it.authoredLessons }
        assertEquals(132, batch4Lessons.size)
        assertEquals("kt-lesson-131", batch4Lessons.first().id)
        assertEquals("kt-lesson-262", batch4Lessons.last().id)
        assertNull(batch4Lessons.first().previousLessonId)
        assertNull(batch4Lessons.last().nextLessonId)
        for (i in batch4Lessons.indices) {
            if (i > 0) assertEquals(batch4Lessons[i - 1].id, batch4Lessons[i].previousLessonId)
            if (i < batch4Lessons.lastIndex) assertEquals(batch4Lessons[i + 1].id, batch4Lessons[i].nextLessonId)
        }

        // Levels 11-14 form one continuous bidirectional chain (kt-lesson-263..kt-lesson-365)
        val batch5Lessons = course.levels.drop(10).take(4).flatMap { it.authoredLessons }
        assertEquals(103, batch5Lessons.size)
        assertEquals("kt-lesson-263", batch5Lessons.first().id)
        assertEquals("kt-lesson-365", batch5Lessons.last().id)
        assertNull(batch5Lessons.first().previousLessonId)
        assertNull(batch5Lessons.last().nextLessonId)
        for (i in batch5Lessons.indices) {
            if (i > 0) assertEquals(batch5Lessons[i - 1].id, batch5Lessons[i].previousLessonId)
            if (i < batch5Lessons.lastIndex) assertEquals(batch5Lessons[i + 1].id, batch5Lessons[i].nextLessonId)
        }
    }

    @Test
    fun `quiz evaluator handles all 6 question types including multiple choice accurately`() {
        val questions = listOf(
            QuizQuestion("q1", "l1", QuizQuestionType.SINGLE_CHOICE_MCQ, "Q1", null, listOf("A", "B"), setOf(1), "B is correct"),
            QuizQuestion("q2", "l1", QuizQuestionType.MULTIPLE_CHOICE, "Q2", null, listOf("A", "B", "C"), setOf(0, 2), "A and C"),
            QuizQuestion("q3", "l1", QuizQuestionType.TRUE_FALSE, "Q3", null, listOf("True", "False"), setOf(0), "True"),
            QuizQuestion("q4", "l1", QuizQuestionType.CODE_OUTPUT_PREDICTION, "Q4", "println(2+2)", listOf("2", "4"), setOf(1), "4"),
            QuizQuestion("q5", "l1", QuizQuestionType.FIND_THE_ERROR, "Q5", "val x = ", listOf("Syntax", "None"), setOf(0), "Syntax"),
            QuizQuestion("q6", "l1", QuizQuestionType.CODE_UNDERSTANDING, "Q6", "val x = 1", listOf("Immutable", "Mutable"), setOf(0), "val is immutable"),
        )
        val quiz = LessonQuiz(
            id = "quiz-test",
            lessonId = "l1",
            title = "Test Quiz",
            passingPercentage = 70,
            questions = questions,
        )

        // Partial selection on multi-choice must fail
        val partialEval = QuizEvaluator.evaluateQuestion(questions[1], setOf(0))
        assertFalse(partialEval.isCorrect)

        // All correct answers => 100% pass
        val allCorrect = mapOf(
            "q1" to setOf(1),
            "q2" to setOf(0, 2),
            "q3" to setOf(0),
            "q4" to setOf(1),
            "q5" to setOf(0),
            "q6" to setOf(0),
        )
        val passResult = QuizEvaluator.evaluateQuiz("c1", quiz, allCorrect, 1000L)
        assertEquals(6, passResult.correctAnswers)
        assertEquals(0, passResult.incorrectAnswers)
        assertEquals(100, passResult.percentage)
        assertTrue(passResult.passed)

        // Only 3/6 correct => 50% (< 70%) fail
        val halfCorrect = mapOf(
            "q1" to setOf(1),
            "q2" to setOf(0), // partial -> wrong
            "q3" to setOf(0),
            "q4" to setOf(1),
            "q5" to setOf(1), // wrong
            "q6" to setOf(1), // wrong
        )
        val failResult = QuizEvaluator.evaluateQuiz("c1", quiz, halfCorrect, 2000L)
        assertEquals(3, failResult.correctAnswers)
        assertEquals(3, failResult.incorrectAnswers)
        assertEquals(50, failResult.percentage)
        assertFalse(failResult.passed)
    }

    @Test
    fun `opening lesson does not auto complete and duplicate completion does not inflate`() = runTest {
        val repo = LocalAcademyRepository(clockProvider = { 5000L })
        val courseId = KotlinCurriculumCatalog.KOTLIN_COURSE_ID

        // Open lesson 1 -> marks IN_PROGRESS in module, does NOT mark completed
        val opened = repo.recordLessonOpened(courseId, "kt-lesson-001")
        assertTrue(opened.isSuccess)
        assertTrue(repo.userProgress.value.completedLessonIds.isEmpty())
        assertEquals("kt-lesson-001", repo.userProgress.value.lastOpenedLessonByCourse[courseId])

        val module1 = KotlinCurriculumCatalog.findModule(
            KotlinCurriculumCatalog.completeKotlinCourse,
            "kt-level-01-module-01",
        )!!
        val inProgressSummary = repo.calculateModuleProgress(module1, repo.userProgress.value)
        assertEquals(LessonProgressStatus.IN_PROGRESS, inProgressSummary.status)
        assertEquals(0, inProgressSummary.completedLessons)

        // Mark completed twice -> set size remains 1
        repo.markLessonCompleted(courseId, "kt-lesson-001")
        repo.markLessonCompleted(courseId, "kt-lesson-001")
        assertEquals(1, repo.userProgress.value.completedLessonIds.size)

        // Complete second lesson in module 1 -> module 1 completes, unauthored levels stay 0
        repo.markLessonCompleted(courseId, "kt-lesson-002")
        val doneSummary = repo.calculateModuleProgress(module1, repo.userProgress.value)
        assertEquals(LessonProgressStatus.COMPLETED, doneSummary.status)
        assertEquals(100, doneSummary.progressPercent)

        val courseSummary = repo.calculateCourseProgress(
            KotlinCurriculumCatalog.completeKotlinCourse,
            repo.userProgress.value,
        )
        assertEquals(2, courseSummary.completedLessons)
        assertEquals(262, courseSummary.totalLessons)
        assertEquals(1, courseSummary.completedModules)
        assertEquals(0, courseSummary.completedLevels)
    }

    @Test
    fun `submitQuizAttempt evaluates and stores attempt score on repository`() = runTest {
        val repo = LocalAcademyRepository(clockProvider = { 9999L })
        val course = KotlinCurriculumCatalog.completeKotlinCourse
        val lesson1 = KotlinCurriculumCatalog.findLesson(course, "kt-lesson-001")!!
        val correctSelections = lesson1.quizQuestions.associate { it.id to it.correctOptionIndices }

        val result = repo.submitQuizAttempt(course.id, lesson1.id, correctSelections)
        assertTrue(result.isSuccess)
        val attempt = result.getOrThrow()
        assertEquals(100, attempt.percentage)
        assertTrue(attempt.passed)
        assertEquals(100, repo.userProgress.value.quizScoresByLessonId[lesson1.id])
        assertEquals(1, repo.userProgress.value.quizAttempts.size)
    }

    @Test
    fun `search finds authored lessons, modules, and levels accurately`() {
        val repo = LocalAcademyRepository()

        val lessonResults = repo.searchCurriculum("Simple Calculator")
        assertTrue(lessonResults.any { it.type == SearchResultType.LESSON && it.lessonId == "kt-lesson-027" })

        val dsaResults = repo.searchCurriculum("Binary Search")
        assertTrue(dsaResults.any { it.type == SearchResultType.LESSON && it.lessonId?.startsWith("kt-lesson-") == true })

        val nullSafetyResults = repo.searchCurriculum("Elvis Operator")
        assertTrue(nullSafetyResults.any { it.type == SearchResultType.LESSON && it.lessonId?.startsWith("kt-lesson-") == true })

        val levelResults = repo.searchCurriculum("Coroutines")
        assertTrue(levelResults.any { it.title.contains("Coroutines and Concurrency") })

        val emptyResults = repo.searchCurriculum("nonexistent_xyz_language")
        assertTrue(emptyResults.isEmpty())
    }

    @Test
    fun `navigation route builders format module, lesson, and quiz routes`() {
        val courseId = KotlinCurriculumCatalog.KOTLIN_COURSE_ID
        assertEquals("course_details/$courseId", AppRoutes.courseDetails(courseId))
        assertEquals("course_contents/$courseId", AppRoutes.courseContents(courseId))
        assertEquals(
            "module_details/$courseId/kt-level-01-module-01",
            AppRoutes.moduleDetails(courseId, "kt-level-01-module-01"),
        )
        assertEquals(
            "lesson_details/$courseId/kt-lesson-001",
            AppRoutes.lessonDetails(courseId, "kt-lesson-001"),
        )
        assertEquals(
            "quiz/$courseId/kt-lesson-001",
            AppRoutes.quiz(courseId, "kt-lesson-001"),
        )
    }

    @Test
    fun `viewModel updates settings, completion, bookmarks, and handles error state`() = runTest {
        val viewModel = AcademyViewModel(LocalAcademyRepository())
        advanceUntilIdle()

        val state = viewModel.uiState.first { it is CurriculumUiState.Success } as CurriculumUiState.Success
        assertNotNull(state.data.kotlinCourse)
        assertEquals(365, state.data.kotlinProgress?.totalLessons)

        viewModel.setThemePreference(ThemePreference.LIGHT)
        viewModel.setReadingFontSize(ReadingFontSize.LARGE)
        viewModel.setShowLineNumbers(false)
        viewModel.toggleLessonCompleted(KotlinCurriculumCatalog.KOTLIN_COURSE_ID, "kt-lesson-001")
        viewModel.toggleBookmark(
            targetId = "kt-lesson-001",
            targetType = BookmarkTargetType.LESSON,
            title = "What Is Kotlin & Why It Exists",
            subtitle = "Module 1",
            courseId = KotlinCurriculumCatalog.KOTLIN_COURSE_ID,
        )
        advanceUntilIdle()

        val updated = viewModel.uiState.first { stateValue ->
            stateValue is CurriculumUiState.Success &&
                stateValue.data.settings.themePreference == ThemePreference.LIGHT &&
                stateValue.data.settings.readingFontSize == ReadingFontSize.LARGE &&
                !stateValue.data.settings.showLineNumbersInCode &&
                "kt-lesson-001" in stateValue.data.userProgress.completedLessonIds &&
                "kt-lesson-001" in stateValue.data.bookmarkedTargetIds
        } as CurriculumUiState.Success
        assertEquals(ThemePreference.LIGHT, updated.data.settings.themePreference)
        assertEquals(ReadingFontSize.LARGE, updated.data.settings.readingFontSize)
        assertFalse(updated.data.settings.showLineNumbersInCode)
        assertTrue("kt-lesson-001" in updated.data.userProgress.completedLessonIds)
        assertTrue("kt-lesson-001" in updated.data.bookmarkedTargetIds)

        val emptyRepo = LocalAcademyRepository(initialLanguages = emptyList(), initialCourses = emptyList())
        val errorViewModel = AcademyViewModel(emptyRepo)
        advanceUntilIdle()
        val errorState = errorViewModel.uiState.first { it is CurriculumUiState.Error }
        assertTrue(errorState is CurriculumUiState.Error)
    }
}
