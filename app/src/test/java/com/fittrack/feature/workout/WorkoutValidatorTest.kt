package com.fittrack.feature.workout

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

/**
 * Unit tests for [WorkoutValidator] (runs on the JVM: ./gradlew test).
 * TODO() makes a test FAIL until you replace it with a real implementation.
 */
class WorkoutValidatorTest {

    private val today = LocalDate.of(2026, 12, 10)

    // TODO [W3-TOAN-03] Implement every test below (arrange input -> call WorkoutValidator.validate(input, today) -> assert).

    @Test
    fun validInput_isValid() {
        // duration "30", calories "300", date = today  -> result.isValid == true
        TODO("W3-TOAN-03")
    }

    @Test
    fun emptyDuration_returnsDurationError() {
        // duration "" -> durationError != null and isValid == false
        TODO("W3-TOAN-03")
    }

    @Test
    fun durationOutOfRange_returnsDurationError() {
        // "0" and "601" must both produce a durationError, "600" must not
        TODO("W3-TOAN-03")
    }

    @Test
    fun blankCalories_isAllowed() {
        // calories "" -> caloriesError == null
        TODO("W3-TOAN-03")
    }

    @Test
    fun nonNumericCalories_returnsCaloriesError() {
        // calories "abc" -> caloriesError != null
        TODO("W3-TOAN-03")
    }

    @Test
    fun futureDate_returnsDateError() {
        // date = today.plusDays(1) -> dateError != null
        TODO("W3-TOAN-03")
    }
}
