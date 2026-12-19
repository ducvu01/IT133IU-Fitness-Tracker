package com.fittrack.notification

import com.fittrack.data.model.Goal
import com.fittrack.feature.progress.GoalProgress
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GoalNotifierTest {

    private val goal = Goal(weeklyWorkouts = 3, weeklyMinutes = 90)

    @Test
    fun lastWorkoutCompletesTheGoal_notifies() {
        // before: 2 workouts / 60 min (not achieved); the new 30 min workout makes it 3 / 90
        assertTrue(GoalNotifier.justAchieved(GoalProgress(goal, 3, 90), addedMinutes = 30))
    }

    @Test
    fun goalWasAlreadyAchieved_doesNotNotifyAgain() {
        // before: 3 workouts / 90 min (already achieved); one more workout of 30 min
        assertFalse(GoalNotifier.justAchieved(GoalProgress(goal, 4, 120), addedMinutes = 30))
    }

    @Test
    fun goalStillNotReached_doesNotNotify() {
        assertFalse(GoalNotifier.justAchieved(GoalProgress(goal, 2, 60), addedMinutes = 30))
    }

    @Test
    fun minutesTargetCompletedLast_notifies() {
        // the workout count was already reached (3 workouts, 60 min); the 4th workout of 30 min completes the 90 min target
        assertTrue(GoalNotifier.justAchieved(GoalProgress(goal, 4, 90), addedMinutes = 30))
    }
}
