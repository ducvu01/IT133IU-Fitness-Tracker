package com.fittrack.feature.progress

import com.fittrack.data.model.Goal
import java.time.LocalDate

/** Totals for a single day (one bar in the weekly chart). */
data class DayTotal(
    val date: LocalDate,
    val workouts: Int = 0,
    val minutes: Int = 0,
    val calories: Int = 0
)

/** Totals for one week (Monday..Sunday) plus the 7 daily totals. */
data class WeeklySummary(
    val weekStart: LocalDate,
    val totalWorkouts: Int = 0,
    val totalMinutes: Int = 0,
    val totalCalories: Int = 0,
    val days: List<DayTotal> = emptyList()
)

/** How far the user is towards the weekly [goal]. */
data class GoalProgress(
    val goal: Goal = Goal(),
    val workoutsDone: Int = 0,
    val minutesDone: Int = 0
) {
    val workoutFraction: Float
        get() = if (goal.weeklyWorkouts <= 0) 0f else (workoutsDone.toFloat() / goal.weeklyWorkouts).coerceIn(0f, 1f)

    val minuteFraction: Float
        get() = if (goal.weeklyMinutes <= 0) 0f else (minutesDone.toFloat() / goal.weeklyMinutes).coerceIn(0f, 1f)

    /** Goal achieved = both the workout count and the minutes target are reached. */
    val isAchieved: Boolean
        get() = workoutsDone >= goal.weeklyWorkouts && minutesDone >= goal.weeklyMinutes
}
