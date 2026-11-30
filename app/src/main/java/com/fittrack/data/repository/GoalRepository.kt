package com.fittrack.data.repository

import com.fittrack.data.local.GoalDao
import com.fittrack.data.model.Goal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** Weekly goal storage. [observeGoal] always emits a value (a default goal if none was saved yet). */
interface GoalRepository {
    fun observeGoal(): Flow<Goal>
    suspend fun saveGoal(goal: Goal): Result<Unit>
}

class OfflineGoalRepository(private val dao: GoalDao) : GoalRepository {

    // TODO [W1-DUC-04] Implement both functions using the GoalDao from W1-DUC-02
    //   - observeGoal(): map the nullable DAO flow to a non-null Goal (use Goal() as the default)
    //   - saveGoal(goal): dao.upsert(goal) inside runCatching and return the Result

    override fun observeGoal(): Flow<Goal> = flowOf(Goal())

    override suspend fun saveGoal(goal: Goal): Result<Unit> =
        Result.failure(UnsupportedOperationException("TODO W1-DUC-04"))
}
