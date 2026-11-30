package com.fittrack.feature.workout

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.fittrack.data.model.WorkoutType
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.navigation.Routes
import com.fittrack.notification.GoalNotifier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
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
        // TODO [W2-TOAN-01] When workoutId != -1L load the workout (workoutRepository.getById) in viewModelScope.launch
        //   and copy its values into _uiState (type, duration, calories, date, notes as Strings).
        //   If it does not exist, set errorMessage = "Workout not found".
    }

    fun onTypeChange(type: WorkoutType) = _uiState.update { it.copy(type = type) }
    fun onDurationChange(value: String) = _uiState.update { it.copy(duration = value) }
    fun onCaloriesChange(value: String) = _uiState.update { it.copy(calories = value) }
    fun onDateChange(date: LocalDate) = _uiState.update { it.copy(date = date) }
    fun onNotesChange(value: String) = _uiState.update { it.copy(notes = value) }
    fun onErrorShown() = _uiState.update { it.copy(errorMessage = null) }

    // TODO [W2-TOAN-02] onSave():
    //   1) validation = WorkoutValidator.validate(WorkoutFormInput(duration, calories, date)); store it in state;
    //      stop if it is not valid
    //   2) calories = the typed value, or CalorieEstimator.estimate(type, minutes) when the field is blank
    //   3) in viewModelScope.launch: set isSaving = true; if workoutId == -1L -> workoutRepository.add(...) else .update(...)
    //      (keep the same id when updating)
    //   4) on success: if a NEW workout was added call goalNotifier.checkAndNotify(minutes); then saved = true
    //      on failure: errorMessage = "Could not save the workout, please try again"; isSaving = false
    fun onSave() {
    }
}
