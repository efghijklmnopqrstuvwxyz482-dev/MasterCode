package com.example.domain.model

enum class ContentAvailabilityStatus {
    ACTIVE,
    CATALOG_OUTLINED,
    COMING_SOON,
}

enum class DifficultyTier(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced"),
    PROFESSIONAL("Professional"),
    EXPERT("Expert"),
}

enum class LessonSectionType(val displayTitle: String, val orderNumber: Int) {
    LESSON_OVERVIEW("1. Lesson Overview", 1),
    LEARNING_OBJECTIVES("2. Learning Objectives", 2),
    INTRODUCTION("3. Introduction", 3),
    THEORY("4. Theory", 4),
    IMPORTANT_DEFINITIONS("5. Important Definitions", 5),
    SYNTAX("6. Syntax", 6),
    SYNTAX_SYMBOL_EXPLANATION("7. Syntax Symbol Explanation", 7),
    COMPLETE_SOURCE_CODE("8. Complete Source Code", 8),
    FILE_PATH_AND_PROJECT_SETUP("9. File Path & Project Setup", 9),
    LINE_BY_LINE_EXPLANATION("10. Line-by-Line Explanation", 10),
    EXPECTED_OUTPUT("11. Expected Output", 11),
    PRACTICAL_ANDROID_EXAMPLE("12. Practical Android Example", 12),
    REAL_WORLD_USE_CASE("13. Real-World Use Case", 13),
    COMMON_MISTAKES("14. Common Mistakes", 14),
    DEBUGGING_GUIDE("15. Debugging Guide", 15),
    PRACTICE_EXERCISES("16. Practice Exercises", 16),
    MINI_PROJECT("17. Mini Project", 17),
    QUIZ("18. Quiz", 18),
    LESSON_SUMMARY("19. Lesson Summary", 19),
    REFERENCES_AND_NEXT_STEPS("20. References & Next Steps", 20),
}

enum class QuizQuestionType(val label: String, val isMultiSelect: Boolean = false) {
    SINGLE_CHOICE_MCQ("Single Choice"),
    MULTIPLE_CHOICE("Multiple Choice", isMultiSelect = true),
    TRUE_FALSE("True / False"),
    CODE_OUTPUT_PREDICTION("Output Prediction"),
    FIND_THE_ERROR("Find the Error"),
    CODE_UNDERSTANDING("Code Understanding"),
}

data class ProgrammingLanguage(
    val id: String,
    val name: String,
    val shortCode: String,
    val tagline: String,
    val description: String,
    val paradigmSummary: String,
    val status: ContentAvailabilityStatus,
    val featuredCourseId: String?,
)

data class Course(
    val id: String,
    val languageId: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val targetAudience: String,
    val prerequisites: List<String>,
    val outcomes: List<String>,
    val status: ContentAvailabilityStatus,
    val isOfflineReadyCatalog: Boolean,
    val levels: List<CourseLevel>,
) {
    val totalLevels: Int get() = levels.size
    val totalModules: Int get() = levels.sumOf { it.modules.size }
    val allLessons: List<CourseLesson>
        get() = levels.flatMap { level -> level.modules.flatMap { it.lessons } }
    val authoredLessons: List<CourseLesson>
        get() = allLessons.filter { it.isContentPublished }
    val totalLessons: Int get() = authoredLessons.size
}

data class CourseLevel(
    val id: String,
    val courseId: String,
    val levelNumber: Int,
    val title: String,
    val summary: String,
    val tier: DifficultyTier,
    val status: ContentAvailabilityStatus,
    val modules: List<CourseModule>,
) {
    val hasPublishedLessonContent: Boolean
        get() = modules.any { module -> module.lessons.any { it.isContentPublished } }
    val authoredLessons: List<CourseLesson>
        get() = modules.flatMap { it.lessons }.filter { it.isContentPublished }
}

data class CourseModule(
    val id: String,
    val levelId: String,
    val orderIndex: Int,
    val title: String,
    val description: String,
    val status: ContentAvailabilityStatus,
    val lessons: List<CourseLesson>,
) {
    val authoredLessons: List<CourseLesson>
        get() = lessons.filter { it.isContentPublished }

    val estimatedMinutes: Int?
        get() = if (authoredLessons.isEmpty()) null else authoredLessons.sumOf { it.estimatedMinutes }
}

data class CourseLesson(
    val id: String,
    val moduleId: String,
    val orderIndex: Int,
    val title: String,
    val shortDescription: String,
    val difficulty: DifficultyTier,
    val estimatedMinutes: Int,
    val learningObjectives: List<String>,
    val introduction: String,
    val topics: List<LessonTopic>,
    val sections: List<LessonSection>,
    val codeExamples: List<CodeExample>,
    val practiceExercises: List<PracticeExercise>,
    val quiz: LessonQuiz? = null,
    val previousLessonId: String? = null,
    val nextLessonId: String? = null,
    val isContentPublished: Boolean = false,
) {
    val hasQuiz: Boolean get() = quiz != null && quiz.questions.isNotEmpty()
    val quizQuestions: List<QuizQuestion> get() = quiz?.questions.orEmpty()
}

data class LessonTopic(
    val id: String,
    val lessonId: String,
    val title: String,
    val summary: String,
)

data class LessonSection(
    val id: String,
    val lessonId: String,
    val type: LessonSectionType,
    val title: String,
    val body: String,
    val orderIndex: Int,
    val isApplicable: Boolean = true,
    val codeBlock: CodeExample? = null,
)

data class CodeExample(
    val id: String,
    val lessonId: String,
    val title: String,
    val filePath: String?,
    val sourceCode: String,
    val lineByLineExplanation: List<String>,
    val expectedOutput: String,
)

data class PracticeExercise(
    val id: String,
    val lessonId: String,
    val title: String,
    val prompt: String,
    val starterCode: String,
    val hint: String,
    val sampleSolution: String = "",
)

data class LessonQuiz(
    val id: String,
    val lessonId: String,
    val title: String,
    val passingPercentage: Int = 70,
    val questions: List<QuizQuestion>,
)

data class QuizQuestion(
    val id: String,
    val lessonId: String,
    val type: QuizQuestionType = QuizQuestionType.SINGLE_CHOICE_MCQ,
    val question: String,
    val codeSnippet: String? = null,
    val options: List<String>,
    val correctOptionIndices: Set<Int>,
    val explanation: String,
) {
    val correctOptionIndex: Int
        get() = correctOptionIndices.firstOrNull() ?: 0
}
