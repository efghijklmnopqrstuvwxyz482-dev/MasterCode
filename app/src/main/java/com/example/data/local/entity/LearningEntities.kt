package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "enrollments")
data class EnrollmentEntity(
    @PrimaryKey val courseId: String,
    val enrolledAtEpochMs: Long,
)

@Entity(tableName = "lesson_completions")
data class LessonCompletionEntity(
    @PrimaryKey val lessonId: String,
    val courseId: String,
    val completedAtEpochMs: Long,
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val targetId: String,
    val targetType: String,
    val title: String,
    val subtitle: String,
    val courseId: String,
    val createdAtEpochMs: Long,
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey val id: String,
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

@Entity(tableName = "lesson_history")
data class LessonHistoryEntity(
    @PrimaryKey val lessonId: String,
    val courseId: String,
    val openedAtEpochMs: Long,
)

@Entity(tableName = "course_last_lessons")
data class CourseLastLessonEntity(
    @PrimaryKey val courseId: String,
    val lessonId: String,
    val updatedAtEpochMs: Long,
)
