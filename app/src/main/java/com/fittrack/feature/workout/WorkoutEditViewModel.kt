package com.fittrack.feature.workout

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.navigation.Routes
import com.fittrack.notification.GoalNotifier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

/** State of the add/edit form. */
data class WorkoutEditUiState(
    val type: WorkoutType = WorkoutType.RUNNING,
    val duration: String = "",
    val calories: String = "",
    val date: LocalDate = LocalDate.now(),
    val notes: String = "",
    val validation: ValidationResult = ValidationResult(),
    val isEditing: Boolean = false,
    val isSaving: Boolean = false,
    val saved: Boolean = false,
    val errorMessage: String? = null
)

class WorkoutEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val workoutRepository: WorkoutRepository,
    private val goalNotifier: GoalNotifier
) : ViewModel() {

    /** -1 means "adding a new workout"; otherwise the id of the workout being edited (nav argument). */
    private val workoutId: Long = savedStateHandle.get<Long>(Routes.ARG_WORKOUT_ID) ?: -1L

    private val _uiState = MutableStateFlow(WorkoutEditUiState(isEditing = workoutId != -1L))
    val uiState: StateFlow<WorkoutEditUiState> = _uiState.asStateFlow()

    init {
        if (workoutId != -1L) loadWorkout(workoutId)
    }

    /** Edit mode: fills the form with the saved workout, or shows an error if it no longer exists. */
    private fun loadWorkout(id: Long) {
        viewModelScope.launch {
            val workout = workoutRepository.getById(id)
            if (workout == null) {
                _uiState.update { it.copy(errorMessage = "Workout not found") }
            } else {
                _uiState.update {
                    it.copy(
                        type = workout.type,
                        duration = workout.durationMinutes.toString(),
                        calories = workout.calories.toString(),
                        date = workout.date,
                        notes = workout.notes
                    )
                }
            }
        }
    }

    fun onTypeChange(type: WorkoutType) = _uiState.update { it.copy(type = type) }
    fun onDurationChange(value: String) = _uiState.update { it.copy(duration = value) }
    fun onCaloriesChange(value: String) = _uiState.update { it.copy(calories = value) }
    fun onDateChange(date: LocalDate) = _uiState.update { it.copy(date = date) }
    fun onNotesChange(value: String) = _uiState.update { it.copy(notes = value) }
    fun onErrorShown() = _uiState.update { it.copy(errorMessage = null) }

    /**
     * Validates the form, estimates calories when the field is blank, then adds or updates the workout.
     * Sets [WorkoutEditUiState.saved] on success or [WorkoutEditUiState.errorMessage] on failure.
     */
    fun onSave() {
        val current = _uiState.value
        if (current.isSaving) return

        val validation = WorkoutValidator.validate(
            WorkoutFormInput(current.duration, current.calories, current.date)
        )
        _uiState.update { it.copy(validation = validation) }
        if (!validation.isValid) return

        val minutes = current.duration.trim().toInt()
        val calories = current.calories.trim().toIntOrNull()
            ?: CalorieEstimator.estimate(current.type, minutes)
        val isNew = workoutId == -1L
        val workout = Workout(
            id = if (isNew) 0 else workoutId,
            typeName = current.type.name,
            durationMinutes = minutes,
            calories = calories,
            dateEpochDay = current.date.toEpochDay(),
            notes = current.notes.trim()
        )

        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            val result: Result<*> =
                if (isNew) workoutRepository.add(workout) else workoutRepository.update(workout)

            if (result.isSuccess) {
                if (isNew) runCatching { goalNotifier.checkAndNotify(minutes, current.date) }
                _uiState.update { it.copy(isSaving = false, saved = true) }
            } else {
                _uiState.update {
                    it.copy(isSaving = false, errorMessage = "Could not save the workout, please try again")
                }
            }
        }
    }
}
