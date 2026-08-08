package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class ABTalksRepository(
    private val userDao: UserDao,
    private val missionDao: MissionDao,
    private val achievementDao: AchievementDao,
    private val leaderboardDao: LeaderboardDao
) {
    val user: Flow<UserEntity?> = userDao.getUser()
    val missions: Flow<List<MissionEntity>> = missionDao.getAllMissions()
    val achievements: Flow<List<AchievementEntity>> = achievementDao.getAllAchievements()
    val leaderboard: Flow<List<LeaderboardEntity>> = leaderboardDao.getLeaderboard()

    suspend fun ensureSeeded() {
        if (userDao.getUserOnce() == null) {
            userDao.insertUser(SeedData.initialUser)
            missionDao.insertMissions(SeedData.getInitialMissions())
            achievementDao.insertAchievements(SeedData.getInitialAchievements())
            leaderboardDao.insertLeaderboard(SeedData.getInitialLeaderboard())
        }
    }

    suspend fun getMissionByDay(day: Int): MissionEntity? {
        return missionDao.getMissionByDay(day)
    }

    suspend fun updateUser(user: UserEntity) {
        userDao.updateUser(user)
    }

    suspend fun completeMission(day: Int, xpGained: Int = 100) {
        val currentUser = userDao.getUserOnce() ?: SeedData.initialUser
        
        // 1. Mark current mission completed
        val currentMission = missionDao.getMissionByDay(day)
        if (currentMission != null) {
            missionDao.updateMission(
                currentMission.copy(
                    status = "completed",
                    completedAt = System.currentTimeMillis()
                )
            )
        }

        // 2. Unlock next day if exists
        val nextDay = day + 1
        val nextMission = missionDao.getMissionByDay(nextDay)
        if (nextMission != null && nextMission.status == "locked") {
            missionDao.updateMission(nextMission.copy(status = "current"))
        }

        // 3. Update user streak, XP, currentDay
        val newXp = currentUser.xp + xpGained
        val newStreak = currentUser.streak + 1
        val newCurrentDay = if (nextDay <= 60) nextDay else 60

        val updatedUser = currentUser.copy(
            xp = newXp,
            streak = newStreak,
            currentDay = newCurrentDay,
            isCompletedState = true,
            isMissedDayState = false
        )
        userDao.updateUser(updatedUser)

        // 4. Check & unlock streak/mission achievements
        val allAchievements = achievementDao.getAllAchievements().firstOrNull() ?: emptyList()
        allAchievements.forEach { ach ->
            if (!ach.isUnlocked) {
                var shouldUnlock = false
                when (ach.id) {
                    "7-day-streak" -> if (newStreak >= 7) shouldUnlock = true
                    "14-day-streak" -> if (newStreak >= 14) shouldUnlock = true
                    "30-day-streak" -> if (newStreak >= 30) shouldUnlock = true
                    "mission-60-champion" -> if (day == 60) shouldUnlock = true
                }
                if (shouldUnlock) {
                    achievementDao.updateAchievement(
                        ach.copy(isUnlocked = true, unlockedAt = System.currentTimeMillis())
                    )
                }
            }
        }

        // 5. Update Leaderboard entry for current user
        val lbList = leaderboardDao.getLeaderboard().firstOrNull() ?: emptyList()
        val userLbEntry = lbList.find { it.isCurrentUser }
        if (userLbEntry != null) {
            leaderboardDao.updateLeaderboardEntry(
                userLbEntry.copy(
                    completedDays = day,
                    streak = newStreak,
                    xp = newXp
                )
            )
        }
    }

    suspend fun resetProgress() {
        userDao.insertUser(SeedData.initialUser.copy(currentDay = 1, streak = 0, xp = 0, isFirstDay = true))
        missionDao.insertMissions(SeedData.getInitialMissions().mapIndexed { index, mission ->
            mission.copy(
                status = if (index == 0) "current" else "locked",
                completedAt = null
            )
        })
        achievementDao.insertAchievements(SeedData.getInitialAchievements().map { 
            it.copy(isUnlocked = false, unlockedAt = null)
        })
    }

    suspend fun saveOnboarding(name: String, college: String, track: String, experience: String, goal: String) {
        val currentUser = userDao.getUserOnce() ?: SeedData.initialUser
        val updated = currentUser.copy(
            name = name.ifBlank { "Arjun Sharma" },
            college = college.ifBlank { "IIT Bombay" },
            track = track,
            experience = experience,
            goal = goal,
            isOnboarded = true
        )
        userDao.updateUser(updated)
    }

    suspend fun setDashboardState(stateName: String) {
        val currentUser = userDao.getUserOnce() ?: SeedData.initialUser
        when (stateName) {
            "first_day" -> userDao.updateUser(currentUser.copy(isFirstDay = true, isMissedDayState = false, isCompletedState = false))
            "missed_day" -> userDao.updateUser(currentUser.copy(isFirstDay = false, isMissedDayState = true, isCompletedState = false))
            "completed" -> userDao.updateUser(currentUser.copy(isFirstDay = false, isMissedDayState = false, isCompletedState = true))
            "active" -> userDao.updateUser(currentUser.copy(isFirstDay = false, isMissedDayState = false, isCompletedState = false))
        }
    }
}
