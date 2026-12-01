package com.fittrack.notification

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.fittrack.FitTrackApp

/** Runs once a day (scheduled by [ReminderScheduler]) and posts the workout reminder. */
class ReminderWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            val app = applicationContext as FitTrackApp
            app.container.notificationHelper.showWorkoutReminder()
            Result.success()
        } catch (_: Exception) {
            Result.failure()
        }
    }
}
