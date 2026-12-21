package com.fittrack.feature.progress

import com.fittrack.data.model.Goal
import com.fittrack.data.model.Workout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ProgressCalculatorTest {

    /** Monday 7 Dec 2026. */
    private val monday = LocalDate.of(2026, 12, 7)

    private fun workout(date: LocalDate, minutes: Int = 30, calories: Int = 300) = Workout(
        typeName = "RUNNING",
        durationMinutes = minutes,
        calories = calories,
        dateEpochDay = date.toEpochDay()
    )

    @Test
    fun startOfWeek_returnsMonday_forMidWeekDate() {
        // Thursday 10 Dec 2026 -> Monday 7 Dec 2026
        assertEquals(monday, ProgressCalculator.startOfWeek(LocalDate.of(2026, 12, 10)))
    }

    @Test
    fun startOfWeek_sundayBelongsToThePreviousMonday() {
        // Sunday 13 Dec 2026 -> Monday 7 Dec 2026
        assertEquals(monday, ProgressCalculator.startOfWeek(LocalDate.of(2026, 12, 13)))
    }

    @Test
    fun dailyTotals_alwaysReturnsSevenDays_withZerosWhenEmpty() {
        val result = ProgressCalculator.dailyTotals(emptyList(), monday)

        assertEquals(7, result.size)
        assertEquals(monday, result.first().date)
        assertEquals(monday.plusDays(6), result.last().date)
        assertTrue(result.all { it.workouts == 0 && it.minutes == 0 && it.calories == 0 })
    }

    @Test
    fun dailyTotals_sumsWorkoutsOfTheSameDay() {
        // two workouts on Wednesday -> workouts = 2, minutes/calories added up
        val wednesday = monday.plusDays(2)
        val workouts = listOf(
            workout(wednesday, minutes = 30, calories = 300),
            workout(wednesday, minutes = 45, calories = 400)
        )

        val result = ProgressCalculator.dailyTotals(workouts, monday)

        assertEquals(2, result[2].workouts)
        assertEquals(75, result[2].minutes)
        assertEquals(700, result[2].calories)
        assertEquals(0, result[1].workouts) // Tuesday untouched
    }

    @Test
    fun goalProgress_isAchieved_onlyWhenBothTargetsAreReached() {
        // Goal(weeklyWorkouts = 2, weeklyMinutes = 60): 2 workouts x 30 min -> achieved; 1 workout x 60 min -> not achieved
        val goal = Goal(weeklyWorkouts = 2, weeklyMinutes = 60)

        val twoShortWorkouts = listOf(workout(monday, 30), workout(monday.plusDays(1), 30))
        val oneLongWorkout = listOf(workout(monday, 60))

        assertTrue(ProgressCalculator.goalProgress(goal, twoShortWorkouts).isAchieved)
        assertFalse(ProgressCalculator.goalProgress(goal, oneLongWorkout).isAchieved)
    }
}