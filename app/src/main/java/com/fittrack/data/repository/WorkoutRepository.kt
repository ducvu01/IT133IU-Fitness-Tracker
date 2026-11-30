package com.fittrack.data.repository

import com.fittrack.data.local.WorkoutDao
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** Single source of truth for workouts. ViewModels only talk to this interface, never to the DAO. */
interface WorkoutRepository {
    fun observeAll(): Flow<List<Workout>>

    /** Workouts whose date is between [startDay] and [endDay] (epoch days, inclusive). */
    fun observeBetween(startDay: Long, endDay: Long): Flow<List<Workout>>

    /** Free-text search + optional type filter (null = all types). */
    fun search(query: String, type: WorkoutType?): Flow<List<Workout>>

    suspend fun getById(id: Long): Workout?

    /** Write operations return [Result] so the UI can show an error message instead of crashing. */
    suspend fun add(workout: Workout): Result<Long>
    suspend fun update(workout: Workout): Result<Unit>
    suspend fun delete(workout: Workout): Result<Unit>
}

class OfflineWorkoutRepository(private val dao: WorkoutDao) : WorkoutRepository {

    override fun observeAll(): Flow<List<Workout>> = dao.observeAll()

    override suspend fun getById(id: Long): Workout? = dao.getById(id)

    // TODO [W1-DUC-03] Replace the placeholders below with real implementations.
    //   - observeBetween / search: delegate to the DAO queries from W1-DUC-01
    //       (search: pass type?.name as the DAO's typeName argument)
    //   - add / update / delete: call the DAO inside runCatching { ... } and return the Result
    //       so exceptions (e.g. SQLiteException) become Result.failure instead of crashing the app.

    override fun observeBetween(startDay: Long, endDay: Long): Flow<List<Workout>> = flowOf(emptyList())

    override fun search(query: String, type: WorkoutType?): Flow<List<Workout>> = flowOf(emptyList())

    override suspend fun add(workout: Workout): Result<Long> =
        Result.failure(UnsupportedOperationException("TODO W1-DUC-03"))

    override suspend fun update(workout: Workout): Result<Unit> =
        Result.failure(UnsupportedOperationException("TODO W1-DUC-03"))

    override suspend fun delete(workout: Workout): Result<Unit> =
        Result.failure(UnsupportedOperationException("TODO W1-DUC-03"))
}
