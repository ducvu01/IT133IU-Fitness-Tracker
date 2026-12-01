package com.fittrack.feature.progress

import com.fittrack.data.model.Goal
import com.fittrack.data.model.Workout
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters
/**
 * Pure functions (no Android, no database) that turn a list of workouts into statistics.
 * Because they are pure they are easy to unit-test: see ProgressCalculatorTest.
 */
object ProgressCalculator {

    fun startOfWeek(date: LocalDate): LocalDate =
        date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

    fun dailyTotals(workouts: List<Workout>, weekStart: LocalDate): List<DayTotal> {
        val byDay = workouts.groupBy { it.date }

        return (0L..6L).map { offset ->
            val day = weekStart.plusDays(offset)
            val dayWorkouts = byDay[day].orEmpty()
            DayTotal(
                date = day,
                workouts = dayWorkouts.size,
                minutes = dayWorkouts.sumOf { it.durationMinutes },
                calories = dayWorkouts.sumOf { it.calories }
            )
        }
    }

    // TODO [W1-THANG-02] weeklySummary(workouts, weekStart): build a WeeklySummary using dailyTotals();
    //   the totals are the sums over the 7 days.
    fun weeklySummary(workouts: List<Workout>, weekStart: LocalDate): WeeklySummary =
        WeeklySummary(weekStart = weekStart)

    // TODO [W1-THANG-02] goalProgress(goal, weekWorkouts): workoutsDone = weekWorkouts.size,
    //   minutesDone = sum of durationMinutes.
    fun goalProgress(goal: Goal, weekWorkouts: List<Workout>): GoalProgress = GoalProgress(goal = goal)
}
