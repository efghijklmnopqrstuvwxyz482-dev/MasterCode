package com.example.data.catalog

import com.example.domain.model.CodeExample
import com.example.domain.model.CourseLesson
import com.example.domain.model.DifficultyTier
import com.example.domain.model.LessonQuiz
import com.example.domain.model.LessonSection
import com.example.domain.model.LessonSectionType
import com.example.domain.model.LessonTopic
import com.example.domain.model.PracticeExercise
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionType

internal data class AuthoredLessonSpec(
    val id: String,
    val moduleId: String,
    val orderIndex: Int,
    val title: String,
    val shortDescription: String,
    val difficulty: DifficultyTier,
    val estimatedMinutes: Int,
    val objectives: List<String>,
    val introduction: String,
    val theory: String,
    val definitions: List<Pair<String, String>>,
    val syntax: String,
    val syntaxSymbols: List<Pair<String, String>>,
    val codeTitle: String,
    val filePath: String,
    val projectSetupNotes: String,
    val sourceCode: String,
    val lineByLine: List<String>,
    val expectedOutput: String,
    val androidExample: String?,
    val realWorldUseCase: String,
    val commonMistakes: List<String>,
    val debuggingGuide: List<String>,
    val exerciseTitle: String,
    val exercisePrompt: String,
    val exerciseStarterCode: String,
    val exerciseHint: String,
    val exerciseSolution: String,
    val miniProject: String?,
    val summary: List<String>,
    val references: List<String>,
    val topics: List<Pair<String, String>>,
    val quizQuestions: List<QuizQuestionSpec>,
    val passingPercentage: Int = 70,
    val previousLessonId: String? = null,
    val nextLessonId: String? = null,
)

internal data class QuizQuestionSpec(
    val type: QuizQuestionType,
    val question: String,
    val codeSnippet: String? = null,
    val options: List<String>,
    val correctIndices: Set<Int>,
    val explanation: String,
)

internal object LessonContentBuilder {

    fun build(spec: AuthoredLessonSpec): CourseLesson {
        val codeId = "${spec.id}-code-01"
        val codeExample = CodeExample(
            id = codeId,
            lessonId = spec.id,
            title = spec.codeTitle,
            filePath = spec.filePath,
            sourceCode = spec.sourceCode.trimIndent(),
            lineByLineExplanation = spec.lineByLine,
            expectedOutput = spec.expectedOutput.trimIndent(),
        )

        val topicModels = spec.topics.mapIndexed { idx, (topicTitle, topicSummary) ->
            LessonTopic(
                id = "${spec.id}-topic-%02d".format(idx + 1),
                lessonId = spec.id,
                title = topicTitle,
                summary = topicSummary,
            )
        }

        val exerciseModel = PracticeExercise(
            id = "${spec.id}-ex-01",
            lessonId = spec.id,
            title = spec.exerciseTitle,
            prompt = spec.exercisePrompt,
            starterCode = spec.exerciseStarterCode.trimIndent(),
            hint = spec.exerciseHint,
            sampleSolution = spec.exerciseSolution.trimIndent(),
        )

        val quizId = "${spec.id}-quiz"
        val quizModels = spec.quizQuestions.mapIndexed { idx, q ->
            QuizQuestion(
                id = "${spec.id}-q-%02d".format(idx + 1),
                lessonId = spec.id,
                type = q.type,
                question = q.question,
                codeSnippet = q.codeSnippet?.trimIndent(),
                options = q.options,
                correctOptionIndices = q.correctIndices,
                explanation = q.explanation,
            )
        }
        val quiz = LessonQuiz(
            id = quizId,
            lessonId = spec.id,
            title = "${spec.title} — Knowledge Check",
            passingPercentage = spec.passingPercentage,
            questions = quizModels,
        )

        val sections = listOf(
            section(
                spec.id,
                LessonSectionType.LESSON_OVERVIEW,
                "${spec.shortDescription}\n\nDifficulty: ${spec.difficulty.label} • Estimated reading & practice time: ${spec.estimatedMinutes} min\nTopics covered:\n" +
                    spec.topics.joinToString("\n") { "• ${it.first}" },
            ),
            section(
                spec.id,
                LessonSectionType.LEARNING_OBJECTIVES,
                spec.objectives.joinToString("\n") { "• $it" },
            ),
            section(spec.id, LessonSectionType.INTRODUCTION, spec.introduction.trimIndent()),
            section(spec.id, LessonSectionType.THEORY, spec.theory.trimIndent()),
            section(
                spec.id,
                LessonSectionType.IMPORTANT_DEFINITIONS,
                spec.definitions.joinToString("\n\n") { (term, def) -> "$term: $def" },
            ),
            section(spec.id, LessonSectionType.SYNTAX, spec.syntax.trimIndent()),
            section(
                spec.id,
                LessonSectionType.SYNTAX_SYMBOL_EXPLANATION,
                spec.syntaxSymbols.joinToString("\n") { (sym, meaning) -> "$sym -> $meaning" },
            ),
            LessonSection(
                id = "${spec.id}-sec-08",
                lessonId = spec.id,
                type = LessonSectionType.COMPLETE_SOURCE_CODE,
                title = LessonSectionType.COMPLETE_SOURCE_CODE.displayTitle,
                body = spec.codeTitle,
                orderIndex = 8,
                isApplicable = true,
                codeBlock = codeExample,
            ),
            section(
                spec.id,
                LessonSectionType.FILE_PATH_AND_PROJECT_SETUP,
                "Target file: ${spec.filePath}\n\n${spec.projectSetupNotes.trimIndent()}",
            ),
            section(
                spec.id,
                LessonSectionType.LINE_BY_LINE_EXPLANATION,
                spec.lineByLine.mapIndexed { i, line -> "${i + 1}. $line" }.joinToString("\n\n"),
            ),
            section(spec.id, LessonSectionType.EXPECTED_OUTPUT, spec.expectedOutput.trimIndent()),
            LessonSection(
                id = "${spec.id}-sec-12",
                lessonId = spec.id,
                type = LessonSectionType.PRACTICAL_ANDROID_EXAMPLE,
                title = LessonSectionType.PRACTICAL_ANDROID_EXAMPLE.displayTitle,
                body = spec.androidExample?.trimIndent()
                    ?: "Not applicable for this foundational pure-Kotlin lesson. Android-specific examples are introduced once core Kotlin syntax is mastered.",
                orderIndex = 12,
                isApplicable = spec.androidExample != null,
            ),
            section(spec.id, LessonSectionType.REAL_WORLD_USE_CASE, spec.realWorldUseCase.trimIndent()),
            section(
                spec.id,
                LessonSectionType.COMMON_MISTAKES,
                spec.commonMistakes.joinToString("\n\n") { "• $it" },
            ),
            section(
                spec.id,
                LessonSectionType.DEBUGGING_GUIDE,
                spec.debuggingGuide.joinToString("\n\n") { "• $it" },
            ),
            section(
                spec.id,
                LessonSectionType.PRACTICE_EXERCISES,
                "${spec.exerciseTitle}\n\n${spec.exercisePrompt.trimIndent()}\n\nStarter Code:\n${spec.exerciseStarterCode.trimIndent()}\n\nHint: ${spec.exerciseHint}\n\nReference Solution:\n${spec.exerciseSolution.trimIndent()}",
            ),
            LessonSection(
                id = "${spec.id}-sec-17",
                lessonId = spec.id,
                type = LessonSectionType.MINI_PROJECT,
                title = LessonSectionType.MINI_PROJECT.displayTitle,
                body = spec.miniProject?.trimIndent()
                    ?: "Not applicable for this individual concept lesson. Complete the Practice Exercise above to consolidate the skill.",
                orderIndex = 17,
                isApplicable = spec.miniProject != null,
            ),
            section(
                spec.id,
                LessonSectionType.QUIZ,
                "This lesson includes a ${quizModels.size}-question interactive quiz (passing threshold: ${spec.passingPercentage}%). Tap \"Start Lesson Quiz\" below to test your mastery.",
            ),
            section(
                spec.id,
                LessonSectionType.LESSON_SUMMARY,
                spec.summary.joinToString("\n") { "• $it" },
            ),
            section(
                spec.id,
                LessonSectionType.REFERENCES_AND_NEXT_STEPS,
                spec.references.joinToString("\n") { "• $it" },
            ),
        )

        return CourseLesson(
            id = spec.id,
            moduleId = spec.moduleId,
            orderIndex = spec.orderIndex,
            title = spec.title,
            shortDescription = spec.shortDescription,
            difficulty = spec.difficulty,
            estimatedMinutes = spec.estimatedMinutes,
            learningObjectives = spec.objectives,
            introduction = spec.introduction.trimIndent(),
            topics = topicModels,
            sections = sections,
            codeExamples = listOf(codeExample),
            practiceExercises = listOf(exerciseModel),
            quiz = quiz,
            previousLessonId = spec.previousLessonId,
            nextLessonId = spec.nextLessonId,
            isContentPublished = true,
        )
    }

    private fun section(
        lessonId: String,
        type: LessonSectionType,
        body: String,
    ): LessonSection = LessonSection(
        id = "$lessonId-sec-%02d".format(type.orderNumber),
        lessonId = lessonId,
        type = type,
        title = type.displayTitle,
        body = body,
        orderIndex = type.orderNumber,
        isApplicable = true,
    )
}
