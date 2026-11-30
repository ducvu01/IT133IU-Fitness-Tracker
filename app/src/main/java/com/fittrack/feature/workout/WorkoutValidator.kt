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

    // TODO [W1-TOAN-01] Implement validate(). Rules:
    //   - duration: required, must be a whole number between 1 and MAX_DURATION_MINUTES
    //       -> e.g. "Enter the duration" / "Duration must be a number" / "Duration must be 1-600 minutes"
    //   - calories: OPTIONAL (blank is valid, the app will estimate it); if not blank it must be a whole number 0..MAX_CALORIES
    //   - date: required (not null) and must not be after [today]
    //   Return a ValidationResult with the message for every invalid field (so all errors show at once).
    fun validate(input: WorkoutFormInput, today: LocalDate = LocalDate.now()): ValidationResult =
        ValidationResult()
}
