package com.fittrack.notification

import android.content.Context

/** Creates the notification channels and builds/shows the two notifications used by the app. */
class NotificationHelper(private val context: Context) {

    companion object {
        const val CHANNEL_REMINDER = "workout_reminder"
        const val CHANNEL_GOAL = "goal_achieved"
        const val ID_REMINDER = 1001
        const val ID_GOAL = 1002
    }

    // TODO [W1-LONG-03] createChannels(): on Android 8+ (Build.VERSION_CODES.O) create two channels
    //   (CHANNEL_REMINDER and CHANNEL_GOAL) with NotificationManager.createNotificationChannel.
    //   Use the names in res/values/strings.xml (channel_reminder_name, channel_goal_name).
    fun createChannels() {
    }

    // TODO [W1-LONG-03] hasPermission(): on Android 13+ (TIRAMISU) return
    //   ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PERMISSION_GRANTED,
    //   on older versions return true.
    fun hasPermission(): Boolean = true

    // TODO [W2-LONG-02] showWorkoutReminder(): if hasPermission(), build a NotificationCompat notification
    //   (small icon R.drawable.ic_notification, title "Time to move!", text "Don't forget today's workout")
    //   with a PendingIntent (FLAG_IMMUTABLE) that opens MainActivity, then notify(ID_REMINDER, ...).
    fun showWorkoutReminder() {
    }

    // TODO [W2-LONG-02] showGoalAchieved(): same as above on CHANNEL_GOAL,
    //   title "Weekly goal achieved!", text "Great job, you hit your goal this week", notify(ID_GOAL, ...).
    fun showGoalAchieved() {
    }
}
