package com.fittrack.notification

import android.content.Context
import java.time.LocalDateTime

/** Schedules / cancels the daily reminder with WorkManager. */
class ReminderScheduler(private val context: Context) {

    companion object {
        const val WORK_NAME = "daily_workout_reminder"

        /**
         * Milliseconds from [now] until the next occurrence of [hour]:[minute].
         * Pure function (no Android classes) so it can be unit-tested in ReminderSchedulerTest.
         */
        fun computeInitialDelayMillis(now: LocalDateTime, hour: Int, minute: Int): Long {
            // TODO [W2-DUC-01] Build today's target time (now.withHour(hour).withMinute(minute).withSecond(0).withNano(0)).
            //   If target is not after now, use tomorrow (plusDays(1)).
            //   Return Duration.between(now, target).toMillis().
            return 0L
        }
    }

    // TODO [W2-DUC-02] schedule(hour, minute): enqueue a unique PeriodicWorkRequest<ReminderWorker> (every 24 hours)
    //   with setInitialDelay(computeInitialDelayMillis(LocalDateTime.now(), hour, minute), TimeUnit.MILLISECONDS)
    //   via WorkManager.getInstance(context).enqueueUniquePeriodicWork(WORK_NAME, ExistingPeriodicWorkPolicy.UPDATE, request)
    fun schedule(hour: Int, minute: Int) {
    }

    // TODO [W2-DUC-02] cancel(): WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    fun cancel() {
    }
}
