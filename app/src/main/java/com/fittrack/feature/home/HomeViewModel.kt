package com.fittrack.feature.home

import androidx.lifecycle.ViewModel
import com.fittrack.data.model.Workout
import com.fittrack.data.repository.WorkoutRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** What the Home screen shows. */
data class HomeUiState(
    val todayWorkouts: Int = 0,
    val todayMinutes: Int = 0,
    val todayCalories: Int = 0,
    val streak: Int = 0,
    val recentWorkouts: List<Workout> = emptyList()
)

class HomeViewModel(private val workoutRepository: WorkoutRepository) : ViewModel() {

    // TODO [W2-THANG-01] Build uiState from workoutRepository.observeAll():
    //   - today's workouts/minutes/calories (workout.date == LocalDate.now())
    //   - streak = StreakCalculator.currentStreak(all, LocalDate.now())
    //   - recentWorkouts = the 3 most recent workouts
    //   Expose it as StateFlow with .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
