package com.example.domain.quiz

import com.example.domain.model.LessonQuiz
import com.example.domain.model.QuizAttemptResult
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionType

data class QuestionEvaluation(
    val questionId: String,
    val selectedIndices: Set<Int>,
    val correctIndices: Set<Int>,
    val isCorrect: Boolean,
    val explanation: String,
)

/**
 * Pure, deterministic quiz evaluation engine supporting all 6 question types.
 */
object QuizEvaluator {

    fun evaluateQuestion(
        question: QuizQuestion,
        selectedIndices: Set<Int>,
    ): QuestionEvaluation {
        val normalizedSelected = if (question.type.isMultiSelect) {
            selectedIndices
        } else {
            selectedIndices.take(1).toSet()
        }

        val isCorrect = normalizedSelected.isNotEmpty() &&
            normalizedSelected == question.correctOptionIndices

        return QuestionEvaluation(
            questionId = question.id,
            selectedIndices = normalizedSelected,
            correctIndices = question.correctOptionIndices,
            isCorrect = isCorrect,
            explanation = question.explanation,
        )
    }

    fun evaluateQuiz(
        courseId: String,
        quiz: LessonQuiz,
        selectionsByQuestionId: Map<String, Set<Int>>,
        attemptedAtEpochMs: Long,
    ): QuizAttemptResult {
        val total = quiz.questions.size
        if (total == 0) {
            return QuizAttemptResult(
                id = "attempt-${quiz.id}-$attemptedAtEpochMs",
                courseId = courseId,
                lessonId = quiz.lessonId,
                quizId = quiz.id,
                totalQuestions = 0,
                correctAnswers = 0,
                incorrectAnswers = 0,
                percentage = 0,
                passingPercentage = quiz.passingPercentage,
                passed = false,
                attemptedAtEpochMs = attemptedAtEpochMs,
            )
        }

        val correctCount = quiz.questions.count { question ->
            val selected = selectionsByQuestionId[question.id].orEmpty()
            evaluateQuestion(question, selected).isCorrect
        }
        val incorrectCount = total - correctCount
        val percentage = ((correctCount.toFloat() / total.toFloat()) * 100f).toInt().coerceIn(0, 100)
        val passed = percentage >= quiz.passingPercentage

        return QuizAttemptResult(
            id = "attempt-${quiz.id}-$attemptedAtEpochMs",
            courseId = courseId,
            lessonId = quiz.lessonId,
            quizId = quiz.id,
            totalQuestions = total,
            correctAnswers = correctCount,
            incorrectAnswers = incorrectCount,
            percentage = percentage,
            passingPercentage = quiz.passingPercentage,
            passed = passed,
            attemptedAtEpochMs = attemptedAtEpochMs,
        )
    }
}
