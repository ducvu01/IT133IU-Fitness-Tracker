package com.fittrack.navigation

/** All navigation routes in one place. */
object Routes {
    const val HOME = "home"
    const val WORKOUTS = "workouts"
    const val PROGRESS = "progress"
    const val SETTINGS = "settings"

    const val ARG_WORKOUT_ID = "workoutId"
    private const val WORKOUT_EDIT = "workout_edit"
    const val WORKOUT_EDIT_ROUTE = "$WORKOUT_EDIT?$ARG_WORKOUT_ID={$ARG_WORKOUT_ID}"

    /** Route for the add/edit form. `id == null` means "add a new workout". */
    fun workoutEdit(id: Long? = null): String =
        if (id == null) WORKOUT_EDIT else "$WORKOUT_EDIT?$ARG_WORKOUT_ID=$id"
}
