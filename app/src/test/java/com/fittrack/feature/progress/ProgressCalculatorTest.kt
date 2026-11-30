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

    // TODO [W3-THANG-03] Implement every test below (use the helper above to create workouts).

    @Test
    fun startOfWeek_returnsMonday_forMidWeekDate() {
        // Thursday 10 Dec 2026 -> Monday 7 Dec 2026
        TODO("W3-THANG-03")
    }

    @Test
    fun startOfWeek_sundayBelongsToThePreviousMonday() {
        // Sunday 13 Dec 2026 -> Monday 7 Dec 2026
        TODO("W3-THANG-03")
    }

    @Test
    fun dailyTotals_alwaysReturnsSevenDays_withZerosWhenEmpty() {
        TODO("W3-THANG-03")
    }

    @Test
    fun dailyTotals_sumsWorkoutsOfTheSameDay() {
        // two workouts on Wednesday -> workouts = 2, minutes/calories added up
        TODO("W3-THANG-03")
    }

    @Test
    fun goalProgress_isAchieved_onlyWhenBothTargetsAreReached() {
        // Goal(weeklyWorkouts = 2, weeklyMinutes = 60): 2 workouts x 30 min -> achieved; 1 workout x 60 min -> not achieved
        TODO("W3-THANG-03")
    }
}
