package com.fittrack.feature.progress

import com.fittrack.data.model.Workout
import java.time.LocalDate

/** Pure function (no Android, no database) that computes the "workout streak" shown on the Home screen. */
object StreakCalculator {

    /**
     * Number of consecutive days, counting backwards, that have at least one workout.
     *
     * If there is no workout today yet, counting starts from yesterday, because the streak is
     * only broken once a full day is missed. Returns 0 when neither today nor yesterday has a workout.
     */
    fun currentStreak(workouts: List<Workout>, today: LocalDate): Int {
        // Several workouts on the same day count as one day
        val workoutDays: Set<LocalDate> = workouts.map { it.date }.toSet()

        var day = if (today in workoutDays) today else today.minusDays(1)
        var streak = 0
        while (day in workoutDays) {
            streak++
            day = day.minusDays(1)
        }
        return streak
    }
}
