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

    // TODO [W1-DUC-01] Add the two queries below (newest workout first: ORDER BY dateEpochDay DESC, id DESC)
    //   1) fun observeBetween(startDay: Long, endDay: Long): Flow<List<Workout>>
    //        -> workouts whose dateEpochDay is between startDay and endDay (both inclusive)
    //   2) fun search(query: String, typeName: String?): Flow<List<Workout>>
    //        -> if typeName is null, do not filter by type; otherwise typeName must match exactly
    //        -> query matches (LIKE '%' || :query || '%') the notes OR the typeName; empty query matches everything
    //   Hint: "(:typeName IS NULL OR typeName = :typeName)" is a handy trick for an optional filter.
}
