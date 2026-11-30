package com.fittrack.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

/**
 * One logged workout (Room entity).
 * The date is stored as an epoch-day (Long) so no TypeConverter is needed and range queries are easy.
 */
@Entity(tableName = "workouts")
data class Workout(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val typeName: String,
    val durationMinutes: Int,
    val calories: Int,
    val dateEpochDay: Long,
    val notes: String = ""
) {
    val type: WorkoutType get() = WorkoutType.fromName(typeName)
    val date: LocalDate get() = LocalDate.ofEpochDay(dateEpochDay)
}
