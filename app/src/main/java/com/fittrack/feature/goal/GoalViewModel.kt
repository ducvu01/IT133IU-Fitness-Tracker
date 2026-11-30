package com.fittrack.feature.goal

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.fittrack.data.repository.GoalRepository
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.feature.progress.GoalProgress

/**
 * Weekly goal logic. This ViewModel deliberately exposes LiveData (the other ViewModels use StateFlow)
 * so the project demonstrates both, as required by the guidelines.
 */
class GoalViewModel(
    private val goalRepository: GoalRepository,
    private val workoutRepository: WorkoutRepository
) : ViewModel() {

    // TODO [W2-THINH-03] goalProgress: build a Flow that combines
    //     goalRepository.observeGoal()  and  workoutRepository.observeBetween(<this week's Monday>, <this week's Sunday>)
    //   -> map each pair with ProgressCalculator.goalProgress(goal, workouts)
    //   -> expose it with .asLiveData()   (import androidx.lifecycle.asLiveData)
    val goalProgress: LiveData<GoalProgress> = MutableLiveData(GoalProgress())

    // TODO [W2-THINH-04] error: LiveData<String?> shown by the edit-goal dialog (null = no error)
    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    // TODO [W2-THINH-04] saveGoal(weeklyWorkouts, weeklyMinutes): validate both are > 0 (and workouts <= 14, minutes <= 3000);
    //   on invalid input post an error message and return; otherwise call goalRepository.saveGoal inside viewModelScope.launch
    //   and post the failure message when the Result is a failure; call onSuccess() when it succeeded (closes the dialog).
    fun saveGoal(weeklyWorkouts: Int, weeklyMinutes: Int, onSuccess: () -> Unit = {}) {
    }

    fun clearError() {
        _error.value = null
    }
}
