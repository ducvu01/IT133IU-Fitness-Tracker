package com.fittrack.notification

import com.fittrack.data.repository.GoalRepository
import com.fittrack.data.repository.WorkoutRepository

/** Decides whether saving a workout just completed the weekly goal and, if so, shows a notification. */
class GoalNotifier(
    private val workoutRepository: WorkoutRepository,
    private val goalRepository: GoalRepository,
    private val notificationHelper: NotificationHelper
) {

    /**
     * Called by WorkoutEditViewModel right after a NEW workout was saved ([addedMinutes] = its duration).
     */
    suspend fun checkAndNotify(addedMinutes: Int) {
        // TODO [W3-DUC-01]
        //   1) goal = goalRepository.observeGoal().first()
        //   2) weekStart = ProgressCalculator.startOfWeek(LocalDate.now());
        //      workouts = workoutRepository.observeBetween(weekStart.toEpochDay(), weekStart.plusDays(6).toEpochDay()).first()
        //   3) now = ProgressCalculator.goalProgress(goal, workouts)
        //   4) before = GoalProgress(goal, now.workoutsDone - 1, now.minutesDone - addedMinutes)
        //   5) if (!before.isAchieved && now.isAchieved) notificationHelper.showGoalAchieved()
        //   (so the notification fires only once, at the moment the goal is reached)
    }
}
