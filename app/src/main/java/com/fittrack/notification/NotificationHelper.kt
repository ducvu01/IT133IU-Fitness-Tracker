package com.fittrack.notification

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.fittrack.MainActivity
import com.fittrack.R

/** Creates the notification channels and builds/shows the two notifications used by the app. */
class NotificationHelper(private val context: Context) {

    companion object {
        const val CHANNEL_REMINDER = "workout_reminder"
        const val CHANNEL_GOAL = "goal_achieved"
        const val ID_REMINDER = 1001
        const val ID_GOAL = 1002
    }

    /** Creates the reminder and goal channels (Android 8+). Safe to call on every app start. */
    fun createChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            val reminderChannel = NotificationChannel(
                CHANNEL_REMINDER,
                context.getString(R.string.channel_reminder_name),
                NotificationManager.IMPORTANCE_DEFAULT
            )

            val goalChannel = NotificationChannel(
                CHANNEL_GOAL,
                context.getString(R.string.channel_goal_name),
                NotificationManager.IMPORTANCE_DEFAULT
            )

            notificationManager.createNotificationChannel(reminderChannel)
            notificationManager.createNotificationChannel(goalChannel)
        }
    }

    /** True when notifications may be shown (POST_NOTIFICATIONS is only required on Android 13+). */
    fun hasPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    /** Shows the daily "time to work out" reminder; does nothing without notification permission. */
    @SuppressLint("MissingPermission")
    fun showWorkoutReminder() {
        if (!hasPermission()) return

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_REMINDER)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Time to move!")
            .setContentText("Don't forget today's workout")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context).notify(ID_REMINDER, notification)
    }

    /** Shows the "weekly goal achieved" notification; does nothing without notification permission. */
    @SuppressLint("MissingPermission")
    fun showGoalAchieved() {
        if (!hasPermission()) return

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_GOAL)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Weekly goal achieved!")
            .setContentText("Great job, you hit your goal this week")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context).notify(ID_GOAL, notification)
    }
}
