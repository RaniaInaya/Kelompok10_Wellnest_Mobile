package com.example.rania_p3.journal.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// MATERI BARU 7: Entity Room, pola NoteEntity dari modul praktikum.
// Tabel memiliki 6 atribut: id, mealName, category, calories, notes, createdAt.
@Entity(tableName = "meal_journal")
data class MealEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val mealName: String,
    val category: String,
    val calories: Int,
    val notes: String,
    val createdAt: Long = System.currentTimeMillis()
)
