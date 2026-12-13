package com.example.rania_p3.journal.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WorkoutHistoryDao {
    @Insert
    suspend fun insert(
        workout: WorkoutHistoryEntity
    )

    @Query(
        "SELECT * FROM workout_history ORDER BY completedAt DESC, id DESC"
    )
    suspend fun getAll(): List<WorkoutHistoryEntity>
}
