package com.fittrack

import android.app.Application
import com.fittrack.di.AppContainer

/**
 * Application class. Owns the [AppContainer] (manual dependency injection) so that every
 * ViewModel / Worker can reach the repositories without a DI framework.
 */
class FitTrackApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        // Notification channels must exist before any notification is posted (Android 8+).
        container.notificationHelper.createChannels()
    }
}
