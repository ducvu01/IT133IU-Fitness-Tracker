package com.fittrack.feature.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import com.fittrack.data.repository.WorkoutRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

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

    /** The current search filter: what the user typed and which type chip is selected. */
    private data class Filter(val query: String, val type: WorkoutType?)

    /**
     * Search results. The query is debounced so Room is not queried on every keystroke,
     * and flatMapLatest cancels the previous search when a new filter arrives.
     */
    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    private val results =
        combine(query.debounce { if (it.isEmpty()) 0L else 300L }, selectedType) { q, type -> Filter(q, type) }
            .flatMapLatest { filter ->
                repository.search(filter.query, filter.type).map { workouts -> filter to workouts }
            }

    /**
     * Everything the screen draws. The raw (not debounced) [query] is combined in separately,
     * so the search field shows each typed character immediately.
     */
    val uiState: StateFlow<WorkoutListUiState> =
        combine(results, query, errorMessage) { (filter, workouts), typed, error ->
            WorkoutListUiState(
                workouts = workouts,
                query = typed,
                selectedType = filter.type,
                isLoading = false,
                errorMessage = error
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = WorkoutListUiState()
        )

    fun onQueryChange(newQuery: String) {
        query.value = newQuery
    }

    fun onTypeSelected(type: WorkoutType?) {
        selectedType.value = type
    }

    /** Deletes [workout]; a database failure is shown to the user instead of crashing the app. */
    fun deleteWorkout(workout: Workout) {
        viewModelScope.launch {
            repository.delete(workout).onFailure {
                errorMessage.value = "Could not delete the workout"
            }
        }
    }

    fun onErrorShown() {
        errorMessage.value = null
    }
}
