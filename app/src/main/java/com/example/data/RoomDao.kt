package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RoomDao {
    // --- Child Profiles ---
    @Query("SELECT * FROM child_profiles")
    fun getAllChildProfilesFlow(): Flow<List<ChildProfile>>

    @Query("SELECT * FROM child_profiles WHERE id = :childId LIMIT 1")
    suspend fun getChildProfileById(childId: Long): ChildProfile?

    @Query("SELECT * FROM child_profiles WHERE parentEmail = :email")
    suspend fun getChildrenOfParent(email: String): List<ChildProfile>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChildProfile(child: ChildProfile): Long

    @Update
    suspend fun updateChildProfile(child: ChildProfile)

    @Query("UPDATE child_profiles SET coins = coins + :amount WHERE id = :childId")
    suspend fun addCoinsToChild(childId: Long, amount: Int)

    @Query("UPDATE child_profiles SET xp = xp + :xpAmount, stars = stars + :starsAmount, gems = gems + :gemsAmount WHERE id = :childId")
    suspend fun rewardChildStats(childId: Long, xpAmount: Int, starsAmount: Int, gemsAmount: Int)

    // --- Parent Accounts ---
    @Query("SELECT * FROM parent_accounts WHERE email = :email LIMIT 1")
    suspend fun getParentAccount(email: String): ParentAccount?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertParentAccount(parent: ParentAccount)

    @Update
    suspend fun updateParentAccount(parent: ParentAccount)

    // --- Lessons ---
    @Query("SELECT * FROM lessons_content WHERE subject = :subjectName")
    fun getLessonsBySubjectFlow(subjectName: String): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons_content")
    suspend fun getAllLessons(): List<LessonEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessons(lessons: List<LessonEntity>)

    @Query("UPDATE lessons_content SET isCompleted = 1 WHERE lessonId = :id")
    suspend fun markLessonCompleted(id: String)

    // --- Achievements ---
    @Query("SELECT * FROM unlocked_achievements WHERE childId = :childId")
    fun getAchievementsForChildFlow(childId: Long): Flow<List<UnlockedAchievement>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievement(achievement: UnlockedAchievement)

    // --- Stories ---
    @Query("SELECT * FROM generated_stories WHERE idChild = :childId ORDER BY id DESC")
    fun getStoriesForChildFlow(childId: Long): Flow<List<GeneratedStory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStory(story: GeneratedStory)

    // --- Quiz Results ---
    @Query("SELECT * FROM quiz_results WHERE childId = :childId ORDER BY id DESC")
    fun getQuizResultsForChildFlow(childId: Long): Flow<List<QuizResult>>

    @Query("SELECT * FROM quiz_results WHERE childId = :childId")
    suspend fun getQuizResultsForChildSync(childId: Long): List<QuizResult>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResult)
}
