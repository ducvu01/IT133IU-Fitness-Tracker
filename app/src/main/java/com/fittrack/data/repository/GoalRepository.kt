package com.fittrack.data.repository

import com.fittrack.data.local.GoalDao
import com.fittrack.data.model.Goal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Weekly goal storage. [observeGoal] always emits a value (a default goal if none was saved yet). */
interface GoalRepository {
    /** The current weekly goal, updated whenever it changes. */
    fun observeGoal(): Flow<Goal>

    /** Saves [goal]; a database failure is returned as [Result.failure] instead of being thrown. */
    suspend fun saveGoal(goal: Goal): Result<Unit>
}

/** [GoalRepository] backed by the local Room database. */
class OfflineGoalRepository(private val dao: GoalDao) : GoalRepository {

    override fun observeGoal(): Flow<Goal> = dao.observeGoal().map { it ?: Goal() }

    // The goals table has a single row, so the id is always forced to 1.
    override suspend fun saveGoal(goal: Goal): Result<Unit> =
        runCatching { dao.upsert(goal.copy(id = 1)) }
}