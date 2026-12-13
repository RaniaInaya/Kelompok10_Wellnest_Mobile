package com.example.rania_p3.journal.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface MealDao {

    // Menampilkan semua catatan makanan
    @Query("SELECT * FROM meal_journal ORDER BY createdAt DESC, id DESC")
    suspend fun getAll(): List<MealEntity>

    // Menyimpan catatan makanan baru
    @Insert
    suspend fun insert(meal: MealEntity)

    // Mengubah catatan makanan
    @Update
    suspend fun update(meal: MealEntity)

    // Menghapus catatan makanan
    @Delete
    suspend fun delete(meal: MealEntity)

    // Mengambil satu catatan berdasarkan ID
    @Query("SELECT * FROM meal_journal WHERE id = :mealId LIMIT 1")
    suspend fun getById(mealId: Int): MealEntity?
}
