package com.fittrack.notification

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

class ReminderSchedulerTest {

    private fun hours(h: Long) = TimeUnit.HOURS.toMillis(h)

    @Test
    fun beforeTargetTime_delayIsUntilLaterToday() {
        val now = LocalDateTime.of(2026, 12, 10, 10, 0)
        assertEquals(hours(8), ReminderScheduler.computeInitialDelayMillis(now, 18, 0))
    }

    @Test
    fun afterTargetTime_delayIsUntilTomorrow() {
        val now = LocalDateTime.of(2026, 12, 10, 19, 0)
        assertEquals(hours(23), ReminderScheduler.computeInitialDelayMillis(now, 18, 0))
    }

    @Test
    fun exactlyAtTargetTime_delayIsUntilTomorrow() {
        val now = LocalDateTime.of(2026, 12, 10, 18, 0, 0)
        assertEquals(hours(24), ReminderScheduler.computeInitialDelayMillis(now, 18, 0))
    }

    @Test
    fun secondsPastTargetTime_delayIsJustUnder24Hours() {
        val now = LocalDateTime.of(2026, 12, 10, 18, 0, 30)
        assertEquals(hours(24) - TimeUnit.SECONDS.toMillis(30), ReminderScheduler.computeInitialDelayMillis(now, 18, 0))
    }

    @Test
    fun targetAfterMidnight_crossesIntoNextDay() {
        val now = LocalDateTime.of(2026, 12, 31, 23, 30)
        assertEquals(hours(1), ReminderScheduler.computeInitialDelayMillis(now, 0, 30))
    }
}
