package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.data.MissionEntity
import com.example.ui.ABTalksViewModel
import com.example.ui.components.AppBottomBar
import com.example.ui.components.AppTopBar
import com.example.ui.components.DesktopSidebar
import com.example.ui.screens.*
import com.example.ui.theme.ABTalksTheme
import com.example.ui.theme.BackgroundDark

class MainActivity : ComponentActivity() {

    private val viewModel: ABTalksViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ABTalksTheme {
                val user by viewModel.user.collectAsState()
                val missions by viewModel.missions.collectAsState()
                val achievements by viewModel.achievements.collectAsState()
                val leaderboard by viewModel.leaderboard.collectAsState()
                val currentRoute by viewModel.currentRoute.collectAsState()

                val timerSeconds by viewModel.focusTimerSeconds.collectAsState()
                val isTimerRunning by viewModel.isTimerRunning.collectAsState()

                val editorCode by viewModel.editorCode.collectAsState()
                val previewCode by viewModel.editorPreviewCode.collectAsState()
                val validationResult by viewModel.codeValidationResult.collectAsState()
                val isValidating by viewModel.isValidating.collectAsState()
                val aiReview by viewModel.aiReviewText.collectAsState()
                val lbFilter by viewModel.leaderboardFilter.collectAsState()

                val configuration = LocalConfiguration.current
                val isWideScreen = configuration.screenWidthDp >= 600

                val streak = user?.streak ?: 11
                val xp = user?.xp ?: 1250

                // Current mission entity determination
                val activeDay = remember(currentRoute) {
                    if (currentRoute.startsWith("mission/")) {
                        currentRoute.substringAfter("mission/").toIntOrNull() ?: 12
                    } else if (currentRoute.startsWith("focus/")) {
                        currentRoute.substringAfter("focus/").toIntOrNull() ?: 12
                    } else if (currentRoute.startsWith("editor/")) {
                        currentRoute.substringAfter("editor/").toIntOrNull() ?: 12
                    } else {
                        user?.currentDay ?: 12
                    }
                }

                val currentMissionEntity = remember(missions, activeDay) {
                    missions.find { it.day == activeDay } ?: missions.find { it.day == 12 }
                }

                val showSystemBars = currentRoute != "landing" && currentRoute != "onboarding" && currentRoute != "auth"

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(BackgroundDark)
                ) {
                    if (isWideScreen && showSystemBars) {
                        DesktopSidebar(
                            currentRoute = currentRoute,
                            onNavigate = { route -> viewModel.navigateTo(route) }
                        )
                    }

                    Scaffold(
                        modifier = Modifier.weight(1f),
                        containerColor = BackgroundDark,
                        topBar = {
                            if (showSystemBars) {
                                AppTopBar(
                                    currentRoute = currentRoute,
                                    streak = streak,
                                    xp = xp,
                                    onNavigate = { route -> viewModel.navigateTo(route) }
                                )
                            }
                        },
                        bottomBar = {
                            if (!isWideScreen && showSystemBars) {
                                AppBottomBar(
                                    currentRoute = currentRoute,
                                    onNavigate = { route -> viewModel.navigateTo(route) }
                                )
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            when {
                                currentRoute == "landing" -> {
                                    LandingScreen(
                                        onStartMission = {
                                            val isOnboarded = user?.isOnboarded ?: true
                                            if (isOnboarded) {
                                                viewModel.navigateTo("dashboard")
                                            } else {
                                                viewModel.navigateTo("onboarding")
                                            }
                                        },
                                        onExploreJourney = { viewModel.navigateTo("dashboard") },
                                        onLoginClick = { viewModel.navigateTo("auth") }
                                    )
                                }

                                currentRoute == "auth" -> {
                                    AuthScreen(
                                        onAuthSuccess = { name, email ->
                                            val currentCollege = user?.college ?: "IIT Bombay"
                                            val currentTrack = user?.track ?: "Android Compose"
                                            val currentExp = user?.experience ?: "Intermediate"
                                            val currentGoal = user?.goal ?: "Build Android Apps"
                                            viewModel.saveOnboarding(name, currentCollege, currentTrack, currentExp, currentGoal)
                                        },
                                        onContinueAsGuest = { viewModel.navigateTo("dashboard") },
                                        onBack = { viewModel.navigateTo("landing") }
                                    )
                                }

                                currentRoute == "onboarding" -> {
                                    OnboardingScreen(
                                        initialName = user?.name ?: "Arjun Sharma",
                                        initialCollege = user?.college ?: "IIT Bombay",
                                        onComplete = { name, college, track, exp, goal ->
                                            viewModel.saveOnboarding(name, college, track, exp, goal)
                                        }
                                    )
                                }

                                currentRoute == "dashboard" -> {
                                    DashboardScreen(
                                        user = user,
                                        missions = missions,
                                        onOpenMission = { day -> viewModel.navigateTo("mission/$day") },
                                        onOpenFocusMode = { day -> viewModel.navigateTo("focus/$day") },
                                        onOpenCodeEditor = { day -> viewModel.navigateTo("editor/$day") },
                                        onSetDashboardState = { state -> viewModel.setDashboardState(state) }
                                    )
                                }

                                currentRoute.startsWith("mission/") -> {
                                    MissionDetailsScreen(
                                        mission = currentMissionEntity,
                                        onOpenFocusMode = { viewModel.navigateTo("focus/$activeDay") },
                                        onOpenCodeEditor = { viewModel.navigateTo("editor/$activeDay") },
                                        onMarkComplete = {
                                            viewModel.validateAndSubmitMission(activeDay)
                                            viewModel.navigateTo("dashboard")
                                        },
                                        onBack = { viewModel.navigateTo("dashboard") }
                                    )
                                }

                                currentRoute.startsWith("focus/") -> {
                                    FocusModeScreen(
                                        mission = currentMissionEntity,
                                        timerSeconds = timerSeconds,
                                        isRunning = isTimerRunning,
                                        onStartTimer = { viewModel.startFocusTimer() },
                                        onPauseTimer = { viewModel.pauseFocusTimer() },
                                        onResetTimer = { viewModel.resetFocusTimer() },
                                        onExitFocus = { viewModel.navigateTo("mission/$activeDay") }
                                    )
                                }

                                currentRoute.startsWith("editor/") -> {
                                    CodeEditorScreen(
                                        mission = currentMissionEntity,
                                        code = editorCode,
                                        previewCode = previewCode,
                                        validationResult = validationResult,
                                        isValidating = isValidating,
                                        aiReview = aiReview,
                                        onCodeChange = { code -> viewModel.updateEditorCode(code) },
                                        onRunPreview = { viewModel.runCodePreview() },
                                        onSubmitMission = { viewModel.validateAndSubmitMission(activeDay) },
                                        onResetCode = { viewModel.resetEditorCode(activeDay) },
                                        onRequestAiReview = { viewModel.requestAiCodeReview(activeDay) },
                                        onBack = { viewModel.navigateTo("mission/$activeDay") }
                                    )
                                }

                                currentRoute == "leaderboard" -> {
                                    LeaderboardScreen(
                                        leaderboard = leaderboard,
                                        selectedFilter = lbFilter,
                                        onFilterChange = { filter -> viewModel.setLeaderboardFilter(filter) }
                                    )
                                }

                                currentRoute == "profile" -> {
                                    ProfileScreen(
                                        user = user,
                                        achievements = achievements,
                                        onOpenSettings = { viewModel.navigateTo("settings") },
                                        onOpenAchievements = { viewModel.navigateTo("achievements") }
                                    )
                                }

                                currentRoute == "achievements" -> {
                                    AchievementsScreen(
                                        achievements = achievements,
                                        onBack = { viewModel.navigateTo("profile") }
                                    )
                                }

                                currentRoute == "developer" -> {
                                    DeveloperInterfaceScreen(
                                        onBack = { viewModel.navigateTo("dashboard") }
                                    )
                                }

                                currentRoute == "settings" -> {
                                    SettingsScreen(
                                        user = user,
                                        onOpenOnboarding = { viewModel.navigateTo("onboarding") },
                                        onResetProgress = { viewModel.resetProgress() },
                                        onBack = { viewModel.navigateTo("profile") }
                                    )
                                }

                                else -> {
                                    DashboardScreen(
                                        user = user,
                                        missions = missions,
                                        onOpenMission = { day -> viewModel.navigateTo("mission/$day") },
                                        onOpenFocusMode = { day -> viewModel.navigateTo("focus/$day") },
                                        onOpenCodeEditor = { day -> viewModel.navigateTo("editor/$day") },
                                        onSetDashboardState = { state -> viewModel.setDashboardState(state) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
