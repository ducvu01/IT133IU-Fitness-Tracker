package com.fittrack.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/** The user's weekly goal. Single-row table: the row always has id = 1. */
@Entity(tableName = "goals")
data class Goal(
    @PrimaryKey val id: Int = 1,
    val weeklyWorkouts: Int = 3,
    val weeklyMinutes: Int = 150
)
