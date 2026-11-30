package com.fittrack.ui.preview

import com.fittrack.data.model.Goal
import com.fittrack.data.model.Workout
import com.fittrack.feature.progress.DayTotal
import com.fittrack.feature.progress.GoalProgress
import com.fittrack.feature.progress.WeeklySummary
import java.time.LocalDate

/** Fake data used only by @Preview functions, so you can design UI without running the app. */
object PreviewData {
    private val monday: LocalDate = LocalDate.of(2026, 12, 7)

    val workouts = listOf(
        Workout(id = 1, typeName = "RUNNING", durationMinutes = 30, calories = 300, dateEpochDay = monday.toEpochDay(), notes = "Morning run"),
        Workout(id = 2, typeName = "GYM", durationMinutes = 45, calories = 270, dateEpochDay = monday.plusDays(2).toEpochDay(), notes = "Upper body"),
        Workout(id = 3, typeName = "YOGA", durationMinutes = 20, calories = 60, dateEpochDay = monday.plusDays(3).toEpochDay())
    )

    val goalProgress = GoalProgress(goal = Goal(weeklyWorkouts = 3, weeklyMinutes = 150), workoutsDone = 2, minutesDone = 90)

    val weeklySummary = WeeklySummary(
        weekStart = monday,
        totalWorkouts = 3,
        totalMinutes = 95,
        totalCalories = 630,
        days = listOf(
            DayTotal(monday, 1, 30, 300),
            DayTotal(monday.plusDays(1)),
            DayTotal(monday.plusDays(2), 1, 45, 270),
            DayTotal(monday.plusDays(3), 1, 20, 60),
            DayTotal(monday.plusDays(4)),
            DayTotal(monday.plusDays(5)),
            DayTotal(monday.plusDays(6))
        )
    )
}
