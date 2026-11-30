package com.fittrack.feature.progress

import com.fittrack.data.model.Workout
import java.time.LocalDate

/** Pure function (no Android, no database) that computes the "workout streak" shown on the Home screen. */
object StreakCalculator {

    // TODO [W1-THINH-03] currentStreak(workouts, today): number of consecutive days with at least one workout,
    //   counting backwards from today. If there is no workout today, start counting from yesterday
    //   (a streak is not broken until a full day is missed). Return 0 when there is no recent workout.
    //   Hint: collect the distinct dates into a Set<LocalDate>, then walk back day by day.
    fun currentStreak(workouts: List<Workout>, today: LocalDate): Int = 0
}
