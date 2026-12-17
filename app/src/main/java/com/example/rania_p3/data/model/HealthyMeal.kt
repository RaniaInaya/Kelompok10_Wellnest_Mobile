
package com.example.rania_p3.data.model

import com.google.gson.annotations.SerializedName

data class HealthyMeal(
    val id: Long,
    val title: String,
    val category: String,
    val calories: Int,
    val description: String,
    val emoji: String,

    val servings: Int,

    @SerializedName("prep_minutes")
    val prepMinutes: Int,

    @SerializedName("cook_minutes")
    val cookMinutes: Int,

    val difficulty: String,
    val ingredients: String,
    val instructions: String,
    val tips: String,
    val allergens: String,

    @SerializedName("storage_notes")
    val storageNotes: String
)
