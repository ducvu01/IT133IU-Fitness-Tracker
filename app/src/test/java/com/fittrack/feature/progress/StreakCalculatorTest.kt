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

    // TODO [W3-THINH-03] Implement every test below with assertEquals(expected, StreakCalculator.currentStreak(list, today)).

    @Test
    fun noWorkouts_returnsZero() {
        TODO("W3-THINH-03")
    }

    @Test
    fun workoutsToday_andPreviousTwoDays_returnsThree() {
        TODO("W3-THINH-03")
    }

    @Test
    fun noWorkoutToday_streakStartsFromYesterday() {
        TODO("W3-THINH-03")
    }

    @Test
    fun gapOfOneFullDay_breaksTheStreak() {
        // workouts today and 2 days ago (yesterday missing) -> streak is 1
        TODO("W3-THINH-03")
    }
}
