package com.fittrack.feature.workout

import com.fittrack.data.model.WorkoutType
import org.junit.Assert.assertEquals
import org.junit.Test

class CalorieEstimatorTest {

    // TODO [W3-TOAN-04] Implement every test below with assertEquals(expected, CalorieEstimator.estimate(type, minutes)).

    @Test
    fun running30Minutes_returns300() {
        // WorkoutType.RUNNING is 10 kcal/min
        TODO("W3-TOAN-04")
    }

    @Test
    fun zeroOrNegativeMinutes_returnsZero() {
        TODO("W3-TOAN-04")
    }

    @Test
    fun result_isRoundedToNearestInt() {
        // pick a type/minutes combination that gives a fractional result and check the rounding
        TODO("W3-TOAN-04")
    }
}
