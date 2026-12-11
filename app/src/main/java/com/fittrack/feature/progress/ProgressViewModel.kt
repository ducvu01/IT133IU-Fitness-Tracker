package com.fittrack.feature.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.data.repository.WorkoutRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.time.LocalDate

/** What the Progress screen shows. */
data class ProgressUiState(
    val weekStart: LocalDate = ProgressCalculator.startOfWeek(LocalDate.now()),
    val summary: WeeklySummary = WeeklySummary(weekStart = weekStart),
    val isCurrentWeek: Boolean = true
)

class ProgressViewModel(private val workoutRepository: WorkoutRepository) : ViewModel() {

    private val weekStart = MutableStateFlow(ProgressCalculator.startOfWeek(LocalDate.now()))

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<ProgressUiState> = weekStart
        .flatMapLatest { start ->
            workoutRepository.observeBetween(start.toEpochDay(), start.plusDays(6).toEpochDay())
                .map { workouts ->
                    ProgressUiState(
                        weekStart = start,
                        summary = ProgressCalculator.weeklySummary(workouts, start),
                        isCurrentWeek = start == currentWeekStart()
                    )
                }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProgressUiState())

    private fun currentWeekStart(): LocalDate = ProgressCalculator.startOfWeek(LocalDate.now())

    fun previousWeek() {
        weekStart.update { it.minusWeeks(1) }
    }

    /** Never goes beyond the current week. */
    fun nextWeek() {
        weekStart.update { current ->
            val next = current.plusWeeks(1)
            if (next.isAfter(currentWeekStart())) current else next
        }
    }
}
