package com.fittrack.notification

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.time.Duration
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

/** Schedules / cancels the daily reminder with WorkManager. */
class ReminderScheduler(private val context: Context) {

    companion object {
        const val WORK_NAME = "daily_workout_reminder"

        /**
         * Milliseconds from [now] until the next occurrence of [hour]:[minute].
         * Pure function (no Android classes) so it can be unit-tested in ReminderSchedulerTest.
         */
        fun computeInitialDelayMillis(now: LocalDateTime, hour: Int, minute: Int): Long {
            var target = now.withHour(hour).withMinute(minute).withSecond(0).withNano(0)
            // Already past (or exactly at) today's time -> the next reminder is tomorrow.
            if (!target.isAfter(now)) target = target.plusDays(1)
            return Duration.between(now, target).toMillis()
        }
    }

    /**
     * Schedules a reminder every 24 hours, first firing at the next [hour]:[minute].
     * Calling it again (e.g. the user changes the time) replaces the existing schedule.
     */
    fun schedule(hour: Int, minute: Int) {
        val delay = computeInitialDelayMillis(LocalDateTime.now(), hour, minute)
        val request = PeriodicWorkRequestBuilder<ReminderWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    /** Stops the daily reminder. */
    fun cancel() {
        WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    }
}