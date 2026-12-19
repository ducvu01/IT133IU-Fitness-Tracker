package com.fittrack.di

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.fittrack.FitTrackApp
import com.fittrack.feature.goal.GoalViewModel
import com.fittrack.feature.home.HomeViewModel
import com.fittrack.feature.progress.ProgressViewModel
import com.fittrack.feature.settings.SettingsViewModel
import com.fittrack.feature.workout.WorkoutEditViewModel
import com.fittrack.feature.workout.WorkoutListViewModel

/** One factory that knows how to build every ViewModel from the [AppContainer]. */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer { WorkoutListViewModel(fitTrackApp().container.workoutRepository) }
        initializer {
            WorkoutEditViewModel(
                savedStateHandle = createSavedStateHandle(),
                workoutRepository = fitTrackApp().container.workoutRepository,
                goalNotifier = fitTrackApp().container.goalNotifier
            )
        }
        initializer { HomeViewModel(fitTrackApp().container.workoutRepository) }
        initializer {
            GoalViewModel(
                goalRepository = fitTrackApp().container.goalRepository,
                workoutRepository = fitTrackApp().container.workoutRepository
            )
        }
        initializer { ProgressViewModel(fitTrackApp().container.workoutRepository) }
        initializer {
            SettingsViewModel(
                settingsDataStore = fitTrackApp().container.settingsDataStore,
                reminderScheduler = fitTrackApp().container.reminderScheduler
            )
        }
    }
}

/** Gets the [FitTrackApp] (and through it the AppContainer) from the ViewModel creation extras. */
fun CreationExtras.fitTrackApp(): FitTrackApp =
    this[APPLICATION_KEY] as FitTrackApp
