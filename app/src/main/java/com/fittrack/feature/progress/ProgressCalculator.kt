package com.fittrack.feature.progress

import com.fittrack.data.model.Goal
import com.fittrack.data.model.Workout
import java.time.LocalDate

/**
 * Pure functions (no Android, no database) that turn a list of workouts into statistics.
 * Because they are pure they are easy to unit-test: see ProgressCalculatorTest.
 */
object ProgressCalculator {

    // TODO [W1-THANG-01] startOfWeek(date): return the Monday of the week containing [date]
    //   (a week runs Monday..Sunday). Hint: date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    fun startOfWeek(date: LocalDate): LocalDate = date

    // TODO [W1-THANG-01] dailyTotals(workouts, weekStart): ALWAYS return exactly 7 DayTotal items
    //   (weekStart .. weekStart + 6 days, in order). Days without workouts have all zeros.
    //   Sum workouts count, durationMinutes and calories of the workouts that fall on each day.
    fun dailyTotals(workouts: List<Workout>, weekStart: LocalDate): List<DayTotal> = emptyList()

    // TODO [W1-THANG-02] weeklySummary(workouts, weekStart): build a WeeklySummary using dailyTotals();
    //   the totals are the sums over the 7 days.
    fun weeklySummary(workouts: List<Workout>, weekStart: LocalDate): WeeklySummary =
        WeeklySummary(weekStart = weekStart)

    // TODO [W1-THANG-02] goalProgress(goal, weekWorkouts): workoutsDone = weekWorkouts.size,
    //   minutesDone = sum of durationMinutes.
    fun goalProgress(goal: Goal, weekWorkouts: List<Workout>): GoalProgress = GoalProgress(goal = goal)
}
