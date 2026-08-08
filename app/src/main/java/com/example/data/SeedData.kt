package com.example.data

object SeedData {

    val initialUser = UserEntity(
        id = 1,
        name = "Arjun Sharma",
        college = "IIT Bombay",
        track = "Full-Stack Web & Mobile",
        experience = "Intermediate",
        goal = "Build 60 Real Production Apps & Crack Top Tech Off-Campus",
        currentDay = 12,
        streak = 11,
        xp = 1250,
        isFirstDay = false,
        isMissedDayState = false,
        isCompletedState = false,
        isOnboarded = true
    )

    fun getInitialMissions(): List<MissionEntity> = listOf(
        MissionEntity(
            day = 1,
            title = "HTML5 Semantic Foundation & Dev Tools Setup",
            description = "Master semantic markup, structure clean documents, and configure modern developer tooling.",
            difficulty = "Beginner",
            estimatedTime = "45 mins",
            category = "Frontend Basics",
            stepsRaw = "1. Setup HTML5 boilerplate | 2. Add landmark elements (<header>, <main>, <nav>, <footer>) | 3. Verify in Browser DevTools",
            requirementsRaw = "Valid HTML5 document structure | Semantic tags used correctly | W3C validation pass",
            resourcesRaw = "HTML5 Semantic Guide|https://developer.mozilla.org",
            starterCode = "<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n  <meta charset=\"UTF-8\">\n  <title>Day 1 Mission</title>\n</head>\n<body>\n  <!-- Write your semantic markup here -->\n</body>\n</html>",
            status = "completed"
        ),
        MissionEntity(
            day = 2,
            title = "CSS Grid & Flexbox Modern Layout Engine",
            description = "Build responsive visual containers using CSS Grid and Flexbox alignment rules.",
            difficulty = "Beginner",
            estimatedTime = "50 mins",
            category = "CSS Layouts",
            stepsRaw = "1. Define grid container | 2. Apply repeat(auto-fit, minmax(280px, 1fr)) | 3. Add flex alignment to headers",
            requirementsRaw = "Responsive grid layout | Mobile breakpoint support | Equal height cards",
            resourcesRaw = "CSS Grid Garden|https://cssgridgarden.com",
            starterCode = "<div class=\"grid-container\">\n  <!-- Grid cards go here -->\n</div>",
            status = "completed"
        ),
        MissionEntity(
            day = 11,
            title = "Stateful React Components & Hooks Essentials",
            description = "Manage dynamic user interface state using useState, useEffect, and custom hooks.",
            difficulty = "Intermediate",
            estimatedTime = "60 mins",
            category = "React Engineering",
            stepsRaw = "1. Define useState for tasks | 2. Add LocalStorage effect hook | 3. Render task list with keys",
            requirementsRaw = "Task CRUD operations | State immutability | LocalStorage persistence",
            resourcesRaw = "React Hooks Docs|https://react.dev",
            starterCode = "function TaskApp() {\n  // State definition here\n}",
            status = "completed"
        ),
        MissionEntity(
            day = 12,
            title = "Mission Control Navigation Shell & Focus Engine",
            description = "Build the mission-critical bottom navigation shell and timer engine for the ABTalks 60 platform.",
            difficulty = "Intermediate",
            estimatedTime = "60 mins",
            category = "Mobile UI Architecture",
            stepsRaw = "1. Build Jetpack Compose Scaffold layout | 2. Integrate Bottom Navigation Bar with 3 active tabs | 3. Implement Coroutine focus timer engine | 4. Integrate Gemini AI review panel",
            requirementsRaw = "Bottom navigation bar with 3 active tabs | Live focus timer state synchronization | Active tab purple tint (#D0BCFF) | Responsive side navigation for wide viewports",
            resourcesRaw = "Jetpack Compose Scaffold|https://developer.android.com | Material Design 3 Tabs|https://m3.material.io",
            starterCode = "<!-- Mission 12 Starter Code -->\n<div class=\"abtalks-shell\">\n  <header class=\"app-header\">\n    <h1>ABTalks 60 - Navigation Shell</h1>\n  </header>\n  <main class=\"viewport\">\n    <!-- Interactive mission canvas -->\n  </main>\n</div>",
            status = "current"
        )
    ) + (13..60).map { day ->
        MissionEntity(
            day = day,
            title = when {
                day <= 20 -> "Day $day: Advanced Frontend & State Architecture"
                day <= 35 -> "Day $day: Backend Systems, Node.js & Database Persistence"
                day <= 45 -> "Day $day: Gemini AI API & Machine Learning Integration"
                else -> "Day $day: Full-Stack Capstone & Production Deployment"
            },
            description = "Master core software engineering principles for Day $day of Mission 60.",
            difficulty = if (day <= 20) "Intermediate" else "Advanced",
            estimatedTime = "60 mins",
            category = if (day <= 20) "Frontend" else if (day <= 35) "Backend" else "AI & Cloud",
            stepsRaw = "1. Read core mission specifications | 2. Implement solution code | 3. Run validation test suite",
            requirementsRaw = "Complete daily coding requirements | Submit before midnight",
            resourcesRaw = "ABTalks Documentation|https://abtalks.example.com",
            starterCode = "// Day $day Mission Starter Code",
            status = "locked"
        )
    }

    fun getInitialAchievements(): List<AchievementEntity> = listOf(
        AchievementEntity("first-flight", "First Flight", "Completed Day 1 Mission successfully.", "General", "rocket_launch", true, System.currentTimeMillis() - 11 * 86400000L),
        AchievementEntity("7-day-streak", "7-Day Streak", "Maintained an unbroken 7-day coding streak.", "Streak", "local_fire_department", true, System.currentTimeMillis() - 5 * 86400000L),
        AchievementEntity("git-master", "Git Master", "Mastered version control and repository workflow.", "Skills", "terminal", true, System.currentTimeMillis() - 3 * 86400000L),
        AchievementEntity("14-day-streak", "14-Day Streak", "Maintain a 14-day continuous coding streak.", "Streak", "local_fire_department", false),
        AchievementEntity("30-day-streak", "30-Day Streak", "Complete half of Mission 60 without breaking streak.", "Streak", "workspace_premium", false),
        AchievementEntity("frontend-builder", "Frontend Builder", "Complete 15 frontend & UI engineering missions.", "Missions", "code", false),
        AchievementEntity("backend-builder", "Backend Builder", "Complete 15 backend & database missions.", "Missions", "storage", false),
        AchievementEntity("ai-explorer", "AI Explorer", "Build 5 Gemini AI powered applications.", "AI", "auto_awesome", false),
        AchievementEntity("consistency-king", "Consistency King", "Log in and submit missions for 30 consecutive days.", "General", "emoji_events", false),
        AchievementEntity("mission-60-champion", "Mission 60 Champion", "Successfully conquer all 60 missions of ABTalks 60.", "Mastery", "trophy", false)
    )

    fun getInitialLeaderboard(): List<LeaderboardEntity> = listOf(
        LeaderboardEntity("user-1", 1, "Priya Nair", "IIT Delhi", 42, 42, 4500, false, "#FF7043"),
        LeaderboardEntity("user-2", 2, "Arjun Sharma", "IIT Bombay", 11, 11, 1250, true, "#A078FF"),
        LeaderboardEntity("user-3", 3, "Rahul Verma", "BITS Pilani", 38, 5, 3900, false, "#42A5F5"),
        LeaderboardEntity("user-4", 4, "Ananya Roy", "NIT Trichy", 35, 14, 3600, false, "#4CAF50"),
        LeaderboardEntity("user-5", 5, "Siddharth Das", "IIIT Hyderabad", 30, 8, 3100, false, "#AB47BC")
    )
}
