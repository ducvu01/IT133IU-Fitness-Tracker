package com.fittrack.feature.progress

import com.fittrack.data.model.Workout
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class StreakCalculatorTest {

    private val today = LocalDate.of(2026, 12, 10)

    private fun workoutOn(date: LocalDate) = Workout(
        typeName = "RUNNING", durationMinutes = 30, calories = 300, dateEpochDay = date.toEpochDay()
    )

    @Test
    fun noWorkouts_returnsZero() {
        assertEquals(0, StreakCalculator.currentStreak(emptyList(), today))
    }

    @Test
    fun workoutsToday_andPreviousTwoDays_returnsThree() {
        val workouts = listOf(workoutOn(today), workoutOn(today.minusDays(1)), workoutOn(today.minusDays(2)))
        assertEquals(3, StreakCalculator.currentStreak(workouts, today))
    }

    @Test
    fun noWorkoutToday_streakStartsFromYesterday() {
        // yesterday and the day before, nothing yet today -> streak is still alive
        val workouts = listOf(workoutOn(today.minusDays(1)), workoutOn(today.minusDays(2)))
        assertEquals(2, StreakCalculator.currentStreak(workouts, today))
    }

    @Test
    fun gapOfOneFullDay_breaksTheStreak() {
        // workouts today and 2 days ago (yesterday missing) -> streak is 1
        val workouts = listOf(workoutOn(today), workoutOn(today.minusDays(2)))
        assertEquals(1, StreakCalculator.currentStreak(workouts, today))
    }
}
