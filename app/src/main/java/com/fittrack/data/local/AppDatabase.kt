package com.fittrack.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.fittrack.data.model.Goal
import com.fittrack.data.model.Workout

/** Room database (Data Persistence requirement). Add a migration if you ever change the schema. */
@Database(entities = [Workout::class, Goal::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun workoutDao(): WorkoutDao
    abstract fun goalDao(): GoalDao

    companion object {
        /** Builds the on-disk database (`fittrack.db`). Called once by [com.fittrack.di.AppContainer]. */
        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "fittrack.db")
                .build()
    }
}
