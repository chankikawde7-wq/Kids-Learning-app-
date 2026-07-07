package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "child_profiles")
data class ChildProfile(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val parentEmail: String,
    val name: String,
    val nickname: String,
    val age: Int,
    val gender: String,
    val className: String,
    val learningLevel: String, // Beginner, Easy, Normal, Advanced
    val schoolName: String,
    val interests: String,
    val favoriteSubject: String,
    
    // Avatar styling (Avatar Builder)
    val avatarHairStyle: String = "Spiky",
    val avatarHairColor: String = "Brown",
    val avatarFaceType: String = "Round",
    val avatarEyeStyle: String = "Happy",
    val avatarSkinTone: String = "Peach",
    val avatarClothes: String = "T-Shirt",
    val avatarAccessories: String = "None",

    // Gamification statistics
    var coins: Int = 120,
    var xp: Int = 250,
    var stars: Int = 15,
    var gems: Int = 5,
    var streakCount: Int = 3,
    val lastActiveDate: String = "2026-06-17",

    // Daily metric trackers
    var screenTimeSecondsToday: Long = 0,
    val lastGoalProgressPercentage: Int = 40
)

@Entity(tableName = "parent_accounts")
data class ParentAccount(
    @PrimaryKey val email: String,
    val firstName: String,
    val lastName: String,
    val mobileNumber: String,
    val country: String,
    val currentSubscriptionType: String = "FREE", // FREE, PRO, FAMILY
    val allowedScreenTimeMinutes: Int = 60,
    val copapaConsentGiven: Boolean = true,
    val pinCode: String = "1234"
)

@Entity(tableName = "lessons_content")
data class LessonEntity(
    @PrimaryKey val lessonId: String,
    val subject: String, // Math, English, Science, GK, Coding
    val category: String, // e.g. "Counting", "Plants", "Grammar", "Scratch"
    val title: String,
    val difficulty: String,
    val readingText: String,
    val xpReward: Int = 20,
    val coinReward: Int = 10,
    val isCompleted: Boolean = false
)

@Entity(tableName = "unlocked_achievements")
data class UnlockedAchievement(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val childId: Long,
    val achievementId: String, // e.g. READING_MASTER, MATH_GENIUS
    val title: String,
    val unlockedDate: String
)

@Entity(tableName = "generated_stories")
data class GeneratedStory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val idChild: Long,
    val title: String,
    val genre: String, // Moral, Bedtime, Adventure, Educational
    val contentText: String,
    val audioKey: String = "",
    val timestamp: String
)

@Entity(tableName = "quiz_results")
data class QuizResult(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val childId: Long,
    val subject: String,
    val score: Int,
    val totalQuestions: Int,
    val xpEarned: Int,
    val coinsEarned: Int,
    val difficulty: String,
    val date: String
)
