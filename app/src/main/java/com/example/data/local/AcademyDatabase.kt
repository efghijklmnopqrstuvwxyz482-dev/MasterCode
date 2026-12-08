package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.LearningDao
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.CourseLastLessonEntity
import com.example.data.local.entity.EnrollmentEntity
import com.example.data.local.entity.LessonCompletionEntity
import com.example.data.local.entity.LessonHistoryEntity
import com.example.data.local.entity.QuizAttemptEntity

@Database(
    entities = [
        EnrollmentEntity::class,
        LessonCompletionEntity::class,
        BookmarkEntity::class,
        QuizAttemptEntity::class,
        LessonHistoryEntity::class,
        CourseLastLessonEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class AcademyDatabase : RoomDatabase() {

    abstract fun learningDao(): LearningDao

    companion object {
        private const val DATABASE_NAME = "codemaster_academy.db"

        @Volatile
        private var instance: AcademyDatabase? = null

        fun getInstance(context: Context): AcademyDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AcademyDatabase::class.java,
                    DATABASE_NAME,
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
