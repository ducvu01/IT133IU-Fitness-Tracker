package com.fittrack.data.repository

import com.fittrack.data.local.WorkoutDao
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import kotlinx.coroutines.flow.Flow

/** Single source of truth for workouts. ViewModels only talk to this interface, never to the DAO. */
interface WorkoutRepository {
    /** All workouts, newest first. */
    fun observeAll(): Flow<List<Workout>>

    /** Workouts whose date is between [startDay] and [endDay] (epoch days, inclusive). */
    fun observeBetween(startDay: Long, endDay: Long): Flow<List<Workout>>

    /** Free-text search + optional type filter (null = all types). */
    fun search(query: String, type: WorkoutType?): Flow<List<Workout>>

    /** Returns the workout with [id], or null when it does not exist. */
    suspend fun getById(id: Long): Workout?

    /** Write operations return [Result] so the UI can show an error message instead of crashing. */
    suspend fun add(workout: Workout): Result<Long>
    suspend fun update(workout: Workout): Result<Unit>
    suspend fun delete(workout: Workout): Result<Unit>
}

/** [WorkoutRepository] backed by the local Room database (offline-first, no network). */
class OfflineWorkoutRepository(private val dao: WorkoutDao) : WorkoutRepository {

    override fun observeAll(): Flow<List<Workout>> = dao.observeAll()

    override fun observeBetween(startDay: Long, endDay: Long): Flow<List<Workout>> =
        dao.observeBetween(startDay, endDay)

    override fun search(query: String, type: WorkoutType?): Flow<List<Workout>> =
        dao.search(query.trim(), type?.name)

    override suspend fun getById(id: Long): Workout? = dao.getById(id)

    // runCatching turns database exceptions (e.g. SQLiteException) into Result.failure instead of a crash.
    override suspend fun add(workout: Workout): Result<Long> = runCatching { dao.insert(workout) }

    override suspend fun update(workout: Workout): Result<Unit> = runCatching { dao.update(workout) }

    override suspend fun delete(workout: Workout): Result<Unit> = runCatching { dao.delete(workout) }
}