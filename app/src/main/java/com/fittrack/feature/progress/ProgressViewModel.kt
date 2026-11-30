package com.fittrack.feature.progress

import androidx.lifecycle.ViewModel
import com.fittrack.data.repository.WorkoutRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

/** What the Progress screen shows. */
data class ProgressUiState(
    val weekStart: LocalDate = ProgressCalculator.startOfWeek(LocalDate.now()),
    val summary: WeeklySummary = WeeklySummary(weekStart = weekStart),
    val isCurrentWeek: Boolean = true
)

class ProgressViewModel(private val workoutRepository: WorkoutRepository) : ViewModel() {

    private val weekStart = MutableStateFlow(ProgressCalculator.startOfWeek(LocalDate.now()))

    // TODO [W2-THANG-02] Build uiState: weekStart.flatMapLatest { start ->
    //     workoutRepository.observeBetween(start.toEpochDay(), start.plusDays(6).toEpochDay())
    //       .map { ProgressUiState(start, ProgressCalculator.weeklySummary(it, start), start == <this week's Monday>) } }
    //   exposed with .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProgressUiState())
    private val _uiState = MutableStateFlow(ProgressUiState())
    val uiState: StateFlow<ProgressUiState> = _uiState.asStateFlow()

    // TODO [W2-THANG-02] previousWeek() / nextWeek(): move weekStart by one week
    //   (nextWeek must not go beyond the current week).
    fun previousWeek() {
    }

    fun nextWeek() {
    }
}
