package com.fittrack.notification

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

/** Runs once a day (scheduled by [ReminderScheduler]) and posts the workout reminder. */
class ReminderWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        // TODO [W2-LONG-03] Get the NotificationHelper from the app container:
        //   (applicationContext as FitTrackApp).container.notificationHelper.showWorkoutReminder()
        //   Wrap it in try/catch and return Result.success() (or Result.failure() when an exception is thrown).
        return Result.success()
    }
}
