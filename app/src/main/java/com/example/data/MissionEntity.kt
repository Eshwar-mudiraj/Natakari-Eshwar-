package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "missions")
data class MissionEntity(
    @PrimaryKey val day: Int,
    val title: String,
    val description: String,
    val difficulty: String, // Beginner, Intermediate, Advanced
    val estimatedTime: String, // e.g. "45 mins"
    val category: String, // HTML, CSS, JavaScript, React, API, Database, Backend, Deployment
    val stepsRaw: String, // Pipe-separated or newline-separated
    val requirementsRaw: String, // Pipe-separated
    val resourcesRaw: String, // Title|URL pair
    val starterCode: String,
    val status: String, // "completed", "current", "locked"
    val completedAt: Long? = null
)
