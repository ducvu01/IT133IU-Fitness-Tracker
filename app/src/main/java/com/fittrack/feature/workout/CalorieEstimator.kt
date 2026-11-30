package com.fittrack.feature.workout

import com.fittrack.data.model.WorkoutType

/** Estimates burned calories when the user leaves the calories field empty. */
object CalorieEstimator {

    // TODO [W1-TOAN-02] estimate(type, minutes) = (type.kcalPerMinute * minutes) rounded to the nearest Int.
    //   Return 0 when minutes <= 0.   Example: RUNNING for 30 min -> 300.
    fun estimate(type: WorkoutType, minutes: Int): Int = 0
}
