package com.fittrack.feature.workout

import com.fittrack.data.model.WorkoutType
import org.junit.Assert.assertEquals
import org.junit.Test

/** Unit tests for [CalorieEstimator]. */
class CalorieEstimatorTest {

    @Test
    fun running30Minutes_returns300() {
        assertEquals(300, CalorieEstimator.estimate(WorkoutType.RUNNING, 30))
    }

    @Test
    fun zeroOrNegativeMinutes_returnsZero() {
        assertEquals(0, CalorieEstimator.estimate(WorkoutType.RUNNING, 0))
        assertEquals(0, CalorieEstimator.estimate(WorkoutType.GYM, -10))
    }

    @Test
    fun result_isRoundedToNearestInt() {
        for (type in WorkoutType.entries) {
            val minutes = 7
            val expected = Math.round(type.kcalPerMinute * minutes).toInt()
            assertEquals(expected, CalorieEstimator.estimate(type, minutes))
        }
        assertEquals(21, CalorieEstimator.estimate(WorkoutType.YOGA, 7))
    }
}
