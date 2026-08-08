package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "Arjun Sharma",
    val college: String = "IIT Bombay",
    val track: String = "Fullstack Web Development",
    val experience: String = "Intermediate",
    val goal: String = "Build Fullstack Apps & Crack Tech Interviews",
    val currentDay: Int = 12,
    val streak: Int = 11,
    val xp: Int = 1250,
    val isFirstDay: Boolean = false,
    val isMissedDayState: Boolean = false,
    val isCompletedState: Boolean = false,
    val isOnboarded: Boolean = true
)
