package com.fittrack.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fittrack.feature.home.HomeScreen
import com.fittrack.feature.progress.ProgressScreen
import com.fittrack.feature.settings.SettingsScreen
import com.fittrack.feature.workout.WorkoutEditScreen
import com.fittrack.feature.workout.WorkoutListScreen

/** The four tabs of the bottom navigation bar. */
enum class BottomDestination(val route: String, val label: String, val icon: ImageVector) {
    HOME(Routes.HOME, "Home", Icons.Filled.Home),
    WORKOUTS(Routes.WORKOUTS, "Workouts", Icons.Filled.FitnessCenter),
    PROGRESS(Routes.PROGRESS, "Progress", Icons.Filled.BarChart),
    SETTINGS(Routes.SETTINGS, "Settings", Icons.Filled.Settings)
}

/** Jetpack Navigation graph + bottom bar. Already wired: do not change unless you add a screen. */
@Composable
fun FitTrackNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = BottomDestination.entries.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    BottomDestination.entries.forEach { dest ->
                        NavigationBarItem(
                            selected = currentRoute == dest.route,
                            onClick = {
                                navController.navigate(dest.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(dest.icon, contentDescription = dest.label) },
                            label = { Text(dest.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            // consumeWindowInsets avoids double padding because every screen has its own Scaffold
            modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(onAddWorkout = { navController.navigate(Routes.workoutEdit()) })
            }
            composable(Routes.WORKOUTS) {
                WorkoutListScreen(
                    onAddClick = { navController.navigate(Routes.workoutEdit()) },
                    onEditClick = { id -> navController.navigate(Routes.workoutEdit(id)) }
                )
            }
            composable(Routes.PROGRESS) { ProgressScreen() }
            composable(Routes.SETTINGS) { SettingsScreen() }
            composable(
                route = Routes.WORKOUT_EDIT_ROUTE,
                arguments = listOf(
                    navArgument(Routes.ARG_WORKOUT_ID) {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) {
                WorkoutEditScreen(onNavigateUp = { navController.popBackStack() })
            }
        }
    }
}
