package com.fittrack.feature.workout

import com.fittrack.data.model.WorkoutType
import kotlin.math.roundToInt

/** Estimates burned calories when the user leaves the calories field empty. */
object CalorieEstimator {

    /** Returns [WorkoutType.kcalPerMinute] x [minutes] rounded to the nearest Int, or 0 when [minutes] <= 0. */
    fun estimate(type: WorkoutType, minutes: Int): Int =
        if (minutes <= 0) 0 else (type.kcalPerMinute * minutes).roundToInt()
}
