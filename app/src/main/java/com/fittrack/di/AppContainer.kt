package com.fittrack.di

import android.content.Context
import com.fittrack.data.local.AppDatabase
import com.fittrack.data.prefs.SettingsDataStore
import com.fittrack.data.repository.GoalRepository
import com.fittrack.data.repository.OfflineGoalRepository
import com.fittrack.data.repository.OfflineWorkoutRepository
import com.fittrack.data.repository.WorkoutRepository
import com.fittrack.notification.GoalNotifier
import com.fittrack.notification.NotificationHelper
import com.fittrack.notification.ReminderScheduler

/** Manual dependency container: one instance of each repository/helper for the whole app. */
class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val database = AppDatabase.create(appContext)

    val workoutRepository: WorkoutRepository = OfflineWorkoutRepository(database.workoutDao())
    val goalRepository: GoalRepository = OfflineGoalRepository(database.goalDao())
    val settingsDataStore = SettingsDataStore(appContext)

    val notificationHelper = NotificationHelper(appContext)
    val reminderScheduler = ReminderScheduler(appContext)
    val goalNotifier = GoalNotifier(workoutRepository, goalRepository, notificationHelper)
}
