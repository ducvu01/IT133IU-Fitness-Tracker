package com.fittrack.feature.workout

import androidx.lifecycle.ViewModel
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import com.fittrack.data.repository.WorkoutRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Everything the workout list screen needs to draw itself. */
data class WorkoutListUiState(
    val workouts: List<Workout> = emptyList(),
    val query: String = "",
    val selectedType: WorkoutType? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class WorkoutListViewModel(private val repository: WorkoutRepository) : ViewModel() {

    private val query = MutableStateFlow("")
    private val selectedType = MutableStateFlow<WorkoutType?>(null)
    private val errorMessage = MutableStateFlow<String?>(null)

    // TODO [W2-THINH-01] Build uiState reactively (replace the placeholder below):
    //   combine(query, selectedType) -> flatMapLatest { (q, type) -> repository.search(q, type) }
    //   then combine with errorMessage and map to WorkoutListUiState(workouts, q, type, isLoading = false, errorMessage)
    //   Expose it with .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), WorkoutListUiState())
    //   (optional: .debounce(300) on the query)
    private val _uiState = MutableStateFlow(WorkoutListUiState())
    val uiState: StateFlow<WorkoutListUiState> = _uiState.asStateFlow()

    fun onQueryChange(newQuery: String) {
        query.value = newQuery
    }

    fun onTypeSelected(type: WorkoutType?) {
        selectedType.value = type
    }

    // TODO [W2-THINH-02] deleteWorkout(): viewModelScope.launch { repository.delete(workout) } and when the Result is a
    //   failure set errorMessage.value = "Could not delete the workout"
    fun deleteWorkout(workout: Workout) {
    }

    fun onErrorShown() {
        errorMessage.value = null
    }
}
