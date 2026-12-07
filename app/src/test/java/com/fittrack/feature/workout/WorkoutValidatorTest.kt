package com.fittrack.feature.workout

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

/** Unit tests for [WorkoutValidator] (runs on the JVM: ./gradlew test). */
class WorkoutValidatorTest {

    private val today = LocalDate.of(2026, 12, 10)

    private fun input(
        duration: String = "30",
        calories: String = "300",
        date: LocalDate? = today
    ) = WorkoutFormInput(duration, calories, date)

    @Test
    fun validInput_isValid() {
        val result = WorkoutValidator.validate(input(), today)

        assertTrue(result.isValid)
    }

    @Test
    fun emptyDuration_returnsDurationError() {
        val result = WorkoutValidator.validate(input(duration = ""), today)

        assertNotNull(result.durationError)
        assertFalse(result.isValid)
    }

    @Test
    fun durationOutOfRange_returnsDurationError() {
        val tooShort = WorkoutValidator.validate(input(duration = "0"), today)
        val tooLong = WorkoutValidator.validate(input(duration = "601"), today)
        val maxAllowed = WorkoutValidator.validate(input(duration = "600"), today)

        assertNotNull(tooShort.durationError)
        assertNotNull(tooLong.durationError)
        assertNull(maxAllowed.durationError)
    }

    @Test
    fun blankCalories_isAllowed() {
        val result = WorkoutValidator.validate(input(calories = ""), today)

        assertNull(result.caloriesError)
        assertTrue(result.isValid)
    }

    @Test
    fun nonNumericCalories_returnsCaloriesError() {
        val result = WorkoutValidator.validate(input(calories = "abc"), today)

        assertNotNull(result.caloriesError)
        assertFalse(result.isValid)
    }

    @Test
    fun futureDate_returnsDateError() {
        val result = WorkoutValidator.validate(input(date = today.plusDays(1)), today)

        assertNotNull(result.dateError)
        assertFalse(result.isValid)
    }
}
