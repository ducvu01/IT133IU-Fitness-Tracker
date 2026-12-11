package com.fittrack.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.data.model.Workout
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.feature.progress.StreakCalculator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate

/** What the Home screen shows. */
data class HomeUiState(
    val todayWorkouts: Int = 0,
    val todayMinutes: Int = 0,
    val todayCalories: Int = 0,
    val streak: Int = 0,
    val recentWorkouts: List<Workout> = emptyList()
)

class HomeViewModel(private val workoutRepository: WorkoutRepository) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = workoutRepository.observeAll()
        .map { all ->
            val today = LocalDate.now()
            val todayList = all.filter { it.date == today }
            HomeUiState(
                todayWorkouts = todayList.size,
                todayMinutes = todayList.sumOf { it.durationMinutes },
                todayCalories = todayList.sumOf { it.calories },
                streak = StreakCalculator.currentStreak(all, today),
                // newest first; id breaks ties between workouts logged on the same day
                recentWorkouts = all
                    .sortedWith(compareByDescending<Workout> { it.dateEpochDay }.thenByDescending { it.id })
                    .take(3)
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}