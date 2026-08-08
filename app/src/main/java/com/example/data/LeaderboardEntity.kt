package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leaderboard")
data class LeaderboardEntity(
    @PrimaryKey val id: String,
    val rank: Int,
    val name: String,
    val college: String,
    val completedDays: Int,
    val streak: Int,
    val xp: Int,
    val isCurrentUser: Boolean = false,
    val avatarColorHex: String = "#A078FF"
)
