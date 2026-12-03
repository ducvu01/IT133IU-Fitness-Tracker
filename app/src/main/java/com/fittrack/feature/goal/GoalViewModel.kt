package com.fittrack.feature.goal

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.fittrack.data.model.Goal
import com.fittrack.data.repository.GoalRepository
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.feature.progress.GoalProgress
import com.fittrack.feature.progress.ProgressCalculator
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * Weekly goal logic. This ViewModel deliberately exposes LiveData (the other ViewModels use StateFlow)
 * so the project demonstrates both, as required by the guidelines.
 */
class GoalViewModel(
    private val goalRepository: GoalRepository,
    private val workoutRepository: WorkoutRepository
) : ViewModel() {

    /** Monday of the current week; the week runs Monday..Sunday. */
    private val weekStart: LocalDate = ProgressCalculator.startOfWeek(LocalDate.now())

    /**
     * Progress towards the weekly goal. Updates by itself when the goal is edited or a workout
     * of this week is added, changed or deleted.
     */
    val goalProgress: LiveData<GoalProgress> =
        combine(
            goalRepository.observeGoal(),
            workoutRepository.observeBetween(weekStart.toEpochDay(), weekStart.plusDays(6).toEpochDay())
        ) { goal, weekWorkouts ->
            ProgressCalculator.goalProgress(goal, weekWorkouts)
        }.asLiveData()

    /** Validation or save error shown by the edit-goal dialog (null = no error). */
    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    /**
     * Validates and saves a new weekly goal. On invalid input or a database failure an error is
     * posted to [error]; [onSuccess] runs (e.g. to close the dialog) only after a successful save.
     */
    fun saveGoal(weeklyWorkouts: Int, weeklyMinutes: Int, onSuccess: () -> Unit = {}) {
        val validationError = when {
            weeklyWorkouts !in 1..MAX_WEEKLY_WORKOUTS ->
                "Workouts per week must be between 1 and $MAX_WEEKLY_WORKOUTS"
            weeklyMinutes !in 1..MAX_WEEKLY_MINUTES ->
                "Minutes per week must be between 1 and $MAX_WEEKLY_MINUTES"
            else -> null
        }
        if (validationError != null) {
            _error.value = validationError
            return
        }

        viewModelScope.launch {
            goalRepository.saveGoal(Goal(weeklyWorkouts = weeklyWorkouts, weeklyMinutes = weeklyMinutes))
                .onSuccess {
                    _error.value = null
                    onSuccess()
                }
                .onFailure { _error.value = "Could not save the goal" }
        }
    }

    fun clearError() {
        _error.value = null
    }

    private companion object {
        const val MAX_WEEKLY_WORKOUTS = 14
        const val MAX_WEEKLY_MINUTES = 3000
    }
}
