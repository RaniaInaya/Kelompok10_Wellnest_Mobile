package com.example.rania_p3.journal.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_history")
data class WorkoutHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val durationMinutes: Int,
    val completedAt: Long = System.currentTimeMillis()
)