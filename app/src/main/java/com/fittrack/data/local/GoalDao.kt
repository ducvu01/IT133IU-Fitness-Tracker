package com.fittrack.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fittrack.data.model.Goal
import kotlinx.coroutines.flow.Flow

/** Room DAO for the single-row `goals` table (the row always has id = 1). */
@Dao
interface GoalDao {

    /** One-shot read of the goal; null when the user never saved one. */
    @Query("SELECT * FROM goals WHERE id = 1")
    suspend fun getGoal(): Goal?

    /** Emits null until the user saves a goal for the first time. */
    @Query("SELECT * FROM goals WHERE id = 1")
    fun observeGoal(): Flow<Goal?>

    /** Inserts the goal, or replaces the existing one. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(goal: Goal)
}