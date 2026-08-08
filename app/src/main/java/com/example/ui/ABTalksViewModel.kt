package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.service.GeminiReviewService
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ABTalksViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application, viewModelScope)
    private val repository = ABTalksRepository(
        userDao = db.userDao(),
        missionDao = db.missionDao(),
        achievementDao = db.achievementDao(),
        leaderboardDao = db.leaderboardDao()
    )

    val user: StateFlow<UserEntity?> = repository.user
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SeedData.initialUser)

    val missions: StateFlow<List<MissionEntity>> = repository.missions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val achievements: StateFlow<List<AchievementEntity>> = repository.achievements
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val leaderboard: StateFlow<List<LeaderboardEntity>> = repository.leaderboard
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Navigation State
    private val _currentRoute = MutableStateFlow("landing")
    val currentRoute: StateFlow<String> = _currentRoute.asStateFlow()

    // Focus Mode Timer State
    private val _focusTimerSeconds = MutableStateFlow(45 * 60)
    val focusTimerSeconds: StateFlow<Int> = _focusTimerSeconds.asStateFlow()

    private val _isTimerRunning = MutableStateFlow(false)
    val isTimerRunning: StateFlow<Boolean> = _isTimerRunning.asStateFlow()

    private var timerJob: Job? = null

    // Code Editor State
    private val _editorCode = MutableStateFlow("")
    val editorCode: StateFlow<String> = _editorCode.asStateFlow()

    private val _editorPreviewCode = MutableStateFlow("")
    val editorPreviewCode: StateFlow<String> = _editorPreviewCode.asStateFlow()

    private val _codeValidationResult = MutableStateFlow<String?>(null)
    val codeValidationResult: StateFlow<String?> = _codeValidationResult.asStateFlow()

    private val _isValidating = MutableStateFlow(false)
    val isValidating: StateFlow<Boolean> = _isValidating.asStateFlow()

    private val _aiReviewText = MutableStateFlow<String?>(null)
    val aiReviewText: StateFlow<String?> = _aiReviewText.asStateFlow()

    // Leaderboard Filter State
    private val _leaderboardFilter = MutableStateFlow("Global")
    val leaderboardFilter: StateFlow<String> = _leaderboardFilter.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            // Set default starter code for Day 12
            val day12 = repository.getMissionByDay(12)
            if (day12 != null) {
                _editorCode.value = day12.starterCode
                _editorPreviewCode.value = day12.starterCode
            }
        }
    }

    fun navigateTo(route: String) {
        _currentRoute.value = route
    }

    fun startFocusTimer() {
        if (_isTimerRunning.value) return
        _isTimerRunning.value = true
        timerJob = viewModelScope.launch {
            while (_focusTimerSeconds.value > 0 && _isTimerRunning.value) {
                delay(1000L)
                _focusTimerSeconds.value = _focusTimerSeconds.value - 1
            }
            if (_focusTimerSeconds.value == 0) {
                _isTimerRunning.value = false
            }
        }
    }

    fun pauseFocusTimer() {
        _isTimerRunning.value = false
        timerJob?.cancel()
    }

    fun resetFocusTimer(minutes: Int = 45) {
        pauseFocusTimer()
        _focusTimerSeconds.value = minutes * 60
    }

    fun updateEditorCode(newCode: String) {
        _editorCode.value = newCode
    }

    fun runCodePreview() {
        _editorPreviewCode.value = _editorCode.value
    }

    fun resetEditorCode(day: Int) {
        viewModelScope.launch {
            val mission = repository.getMissionByDay(day)
            val starter = mission?.starterCode ?: ""
            _editorCode.value = starter
            _editorPreviewCode.value = starter
            _codeValidationResult.value = null
        }
    }

    fun validateAndSubmitMission(day: Int) {
        viewModelScope.launch {
            _isValidating.value = true
            _codeValidationResult.value = null
            delay(800L) // Simulate analysis animation

            val code = _editorCode.value
            val hasNav = code.contains("<nav", ignoreCase = true)
            val hasBottomPos = code.contains("fixed", ignoreCase = true) || code.contains("bottom-0", ignoreCase = true) || code.contains("bottom", ignoreCase = true)
            val hasAccent = code.contains("#D0BCFF", ignoreCase = true) || code.contains("D0BCFF", ignoreCase = true) || code.contains("purple", ignoreCase = true)

            if (hasNav && (hasBottomPos || hasAccent)) {
                repository.completeMission(day, 100)
                _codeValidationResult.value = "SUCCESS: Mission Complete! +100 XP gained & Day ${day + 1} unlocked."
                
                // Fetch AI review asynchronously
                _aiReviewText.value = GeminiReviewService.analyzeCodeAndMission(code, "Build a Responsive Navigation")
            } else {
                _codeValidationResult.value = "ERROR: Navigation requirements not met. Make sure your code contains a <nav> tag with bottom positioning and purple active tint (#D0BCFF)."
            }
            _isValidating.value = false
        }
    }

    fun saveOnboarding(name: String, college: String, track: String, experience: String, goal: String) {
        viewModelScope.launch {
            repository.saveOnboarding(name, college, track, experience, goal)
            _currentRoute.value = "dashboard"
        }
    }

    fun setDashboardState(stateName: String) {
        viewModelScope.launch {
            repository.setDashboardState(stateName)
        }
    }

    fun setLeaderboardFilter(filter: String) {
        _leaderboardFilter.value = filter
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetProgress()
            _focusTimerSeconds.value = 45 * 60
            _isTimerRunning.value = false
            _codeValidationResult.value = null
            _currentRoute.value = "dashboard"
        }
    }

    fun requestAiCodeReview(day: Int) {
        viewModelScope.launch {
            val mission = repository.getMissionByDay(day)
            val title = mission?.title ?: "Mission Day $day"
            _aiReviewText.value = GeminiReviewService.analyzeCodeAndMission(_editorCode.value, title)
        }
    }
}
