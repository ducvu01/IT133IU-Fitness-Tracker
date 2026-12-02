package com.fittrack.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.fittrack.data.model.Workout
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {

    @Insert
    suspend fun insert(workout: Workout): Long

    @Update
    suspend fun update(workout: Workout)

    @Delete
    suspend fun delete(workout: Workout)

    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getById(id: Long): Workout?

    @Query("SELECT * FROM workouts ORDER BY dateEpochDay DESC, id DESC")
    fun observeAll(): Flow<List<Workout>>

    /** Workouts whose date is between [startDay] and [endDay] (epoch days, both inclusive), newest first. */
    @Query(
        "SELECT * FROM workouts " +
                "WHERE dateEpochDay BETWEEN :startDay AND :endDay " +
                "ORDER BY dateEpochDay DESC, id DESC"
    )
    fun observeBetween(startDay: Long, endDay: Long): Flow<List<Workout>>

    /**
     * Free-text search on notes / type name, with an optional exact type filter ([typeName] = null means all types).
     * An empty [query] matches everything.
     */
    @Query(
        "SELECT * FROM workouts " +
                "WHERE (:typeName IS NULL OR typeName = :typeName) " +
                "AND (notes LIKE '%' || :query || '%' OR typeName LIKE '%' || :query || '%') " +
                "ORDER BY dateEpochDay DESC, id DESC"
    )
    fun search(query: String, typeName: String?): Flow<List<Workout>>
}