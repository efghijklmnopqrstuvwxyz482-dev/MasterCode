package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.CourseLastLessonEntity
import com.example.data.local.entity.EnrollmentEntity
import com.example.data.local.entity.LessonCompletionEntity
import com.example.data.local.entity.LessonHistoryEntity
import com.example.data.local.entity.QuizAttemptEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningDao {

    @Query("SELECT * FROM enrollments")
    fun observeEnrollments(): Flow<List<EnrollmentEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEnrollment(entity: EnrollmentEntity)

    @Query("SELECT * FROM lesson_completions")
    fun observeCompletedLessons(): Flow<List<LessonCompletionEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLessonCompletion(entity: LessonCompletionEntity)

    @Query("DELETE FROM lesson_completions WHERE lessonId = :lessonId")
    suspend fun deleteLessonCompletion(lessonId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM lesson_completions WHERE lessonId = :lessonId)")
    suspend fun isLessonCompleted(lessonId: String): Boolean

    @Query("SELECT * FROM bookmarks ORDER BY createdAtEpochMs DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks WHERE targetId = :targetId AND targetType = :targetType LIMIT 1")
    suspend fun findBookmark(targetId: String, targetType: String): BookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(entity: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE id = :bookmarkId")
    suspend fun deleteBookmarkById(bookmarkId: String)

    @Query("SELECT * FROM quiz_attempts ORDER BY attemptedAtEpochMs DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(entity: QuizAttemptEntity)

    @Query("SELECT * FROM lesson_history ORDER BY openedAtEpochMs DESC")
    fun observeLessonHistory(): Flow<List<LessonHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonHistory(entity: LessonHistoryEntity)

    @Query("SELECT * FROM course_last_lessons")
    fun observeCourseLastLessons(): Flow<List<CourseLastLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCourseLastLesson(entity: CourseLastLessonEntity)
}
