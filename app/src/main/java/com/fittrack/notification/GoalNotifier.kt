package com.fittrack.notification

import com.fittrack.data.repository.GoalRepository
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.feature.progress.GoalProgress
import com.fittrack.feature.progress.ProgressCalculator
import kotlinx.coroutines.flow.first
import java.time.LocalDate

/**
 * Decides whether saving a workout just completed the weekly goal and, if so, shows a notification.
 *
 * The notification fires only once: at the moment the goal goes from "not achieved" to "achieved".
 */
class GoalNotifier(
    private val workoutRepository: WorkoutRepository,
    private val goalRepository: GoalRepository,
    private val notificationHelper: NotificationHelper
) {

    /**
     * Called by WorkoutEditViewModel right after a NEW workout was saved.
     *
     * @param addedMinutes duration of the workout that was just saved
     * @param workoutDate the date of that workout; a workout from another week cannot change this week's goal
     */
    suspend fun checkAndNotify(addedMinutes: Int, workoutDate: LocalDate = LocalDate.now()) {
        val weekStart = ProgressCalculator.startOfWeek(LocalDate.now())
        if (ProgressCalculator.startOfWeek(workoutDate) != weekStart) return

        val goal = goalRepository.observeGoal().first()
        val weekWorkouts = workoutRepository
            .observeBetween(weekStart.toEpochDay(), weekStart.plusDays(6).toEpochDay())
            .first()

        val progress = ProgressCalculator.goalProgress(goal, weekWorkouts)
        if (justAchieved(progress, addedMinutes)) {
            notificationHelper.showGoalAchieved()
        }
    }

    companion object {
        /**
         * True when [current] meets the goal but would not have met it before the workout of [addedMinutes] was added.
         * Pure function (no Android classes) so it can be unit-tested.
         */
        fun justAchieved(current: GoalProgress, addedMinutes: Int): Boolean {
            val before = GoalProgress(
                goal = current.goal,
                workoutsDone = current.workoutsDone - 1,
                minutesDone = current.minutesDone - addedMinutes
            )
            return !before.isAchieved && current.isAchieved
        }
    }
}
