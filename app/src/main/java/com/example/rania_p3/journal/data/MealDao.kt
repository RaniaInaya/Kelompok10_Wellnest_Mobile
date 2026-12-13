package com.example.rania_p3.journal.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

// MATERI BARU 7: DAO Room seperti NoteDao di modul (tampil, simpan, hapus).
@Dao
interface MealDao {
    @Query("SELECT * FROM meal_journal ORDER BY createdAt DESC, id DESC")
    suspend fun getAll(): List<MealEntity>

    @Insert
    suspend fun insert(meal: MealEntity)

    @Delete
    suspend fun delete(meal: MealEntity)

    @Update
    suspend fun update(meal: MealEntity)

    @Query("SELECT * FROM meal_journal WHERE id = :mealId LIMIT 1")
    suspend fun getById(mealId: Int): MealEntity?
}
