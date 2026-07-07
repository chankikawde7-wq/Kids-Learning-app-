package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ChildProfile::class,
        ParentAccount::class,
        LessonEntity::class,
        UnlockedAchievement::class,
        GeneratedStory::class,
        QuizResult::class
    ],
    version = 1,
    exportSchema = false
)
abstract class LumiKidsDatabase : RoomDatabase() {
    abstract fun getRoomDao(): RoomDao

    companion object {
        @Volatile
        private var INSTANCE: LumiKidsDatabase? = null

        fun getDatabase(context: Context): LumiKidsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LumiKidsDatabase::class.java,
                    "lumikids_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
