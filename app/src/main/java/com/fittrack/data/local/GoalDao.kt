package com.fittrack.data.local

import androidx.room.Dao
import androidx.room.Query
import com.fittrack.data.model.Goal

@Dao
interface GoalDao {

    @Query("SELECT * FROM goals WHERE id = 1")
    suspend fun getGoal(): Goal?

    // TODO [W1-DUC-02] Add the two functions below
    //   1) fun observeGoal(): Flow<Goal?>   -> @Query on the row with id = 1 (null when the user never set a goal)
    //   2) suspend fun upsert(goal: Goal)    -> @Insert(onConflict = OnConflictStrategy.REPLACE)
}
