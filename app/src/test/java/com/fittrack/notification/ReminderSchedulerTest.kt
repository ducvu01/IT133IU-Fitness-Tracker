package com.fittrack.notification

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

class ReminderSchedulerTest {

    // TODO [W3-DUC-02] Implement every test below using ReminderScheduler.computeInitialDelayMillis(now, hour, minute).

    @Test
    fun beforeTargetTime_delayIsUntilLaterToday() {
        // now = 2026-12-10 10:00, target 18:00 -> 8 hours
        TODO("W3-DUC-02")
    }

    @Test
    fun afterTargetTime_delayIsUntilTomorrow() {
        // now = 2026-12-10 19:00, target 18:00 -> 23 hours
        TODO("W3-DUC-02")
    }

    @Test
    fun exactlyAtTargetTime_delayIsUntilTomorrow() {
        // now = 2026-12-10 18:00:00, target 18:00 -> 24 hours
        TODO("W3-DUC-02")
    }
}
