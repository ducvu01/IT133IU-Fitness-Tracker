package com.fittrack.data.model

/** Kinds of workout the user can log, with a rough calorie burn per minute (used for auto-estimates). */
enum class WorkoutType(val label: String, val kcalPerMinute: Double) {
    RUNNING("Running", 10.0),
    CYCLING("Cycling", 8.0),
    WALKING("Walking", 4.0),
    SWIMMING("Swimming", 9.0),
    GYM("Gym", 6.0),
    YOGA("Yoga", 3.0),
    OTHER("Other", 5.0);

    companion object {
        /** Safe lookup used when reading from the database; unknown names fall back to [OTHER]. */
        fun fromName(name: String): WorkoutType = entries.firstOrNull { it.name == name } ?: OTHER
    }
}
