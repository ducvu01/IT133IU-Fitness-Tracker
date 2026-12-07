package com.fittrack.feature.workout

import java.time.LocalDate

/** Raw text the user typed in the form (validated before saving). */
data class WorkoutFormInput(
    val duration: String,
    val calories: String,
    val date: LocalDate?
)

/** One nullable error message per field; null = that field is valid. */
data class ValidationResult(
    val durationError: String? = null,
    val caloriesError: String? = null,
    val dateError: String? = null
) {
    val isValid: Boolean get() = durationError == null && caloriesError == null && dateError == null
}

/** Input validation for the add/edit form (Error Handling requirement). Pure logic -> unit-tested. */
object WorkoutValidator {
    const val MAX_DURATION_MINUTES = 600
    const val MAX_CALORIES = 5000

    /**
     * Checks every field of [input] and returns all errors at once.
     * Duration is required (1..[MAX_DURATION_MINUTES]), calories are optional (0..[MAX_CALORIES]),
     * and the date is required and must not be after [today].
     */
    fun validate(input: WorkoutFormInput, today: LocalDate = LocalDate.now()): ValidationResult =
        ValidationResult(
            durationError = validateDuration(input.duration),
            caloriesError = validateCalories(input.calories),
            dateError = validateDate(input.date, today)
        )

    private fun validateDuration(text: String): String? {
        val value = text.trim()
        val minutes = value.toIntOrNull()
        return when {
            value.isEmpty() -> "Enter the duration"
            minutes == null -> "Duration must be a number"
            minutes !in 1..MAX_DURATION_MINUTES -> "Duration must be 1-$MAX_DURATION_MINUTES minutes"
            else -> null
        }
    }

    private fun validateCalories(text: String): String? {
        val value = text.trim()
        val calories = value.toIntOrNull()
        return when {
            value.isEmpty() -> null
            calories == null -> "Calories must be a number"
            calories !in 0..MAX_CALORIES -> "Calories must be 0-$MAX_CALORIES"
            else -> null
        }
    }

    private fun validateDate(date: LocalDate?, today: LocalDate): String? = when {
        date == null -> "Choose a date"
        date.isAfter(today) -> "Date cannot be in the future"
        else -> null
    }
}
