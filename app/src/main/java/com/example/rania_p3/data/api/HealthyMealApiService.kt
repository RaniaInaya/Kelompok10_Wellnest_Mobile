
package com.example.rania_p3.data.api

import com.example.rania_p3.data.model.HealthyMeal
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Query

interface HealthyMealApiService {

    @Headers("Accept-Profile: mobile")
    @GET("healthy_meals")
    suspend fun getMeals(
        @Header("apikey") apiKey: String,

        @Query("select")
        columns: String =
            "id,title,category,calories,description,emoji," +
                    "servings,prep_minutes,cook_minutes,difficulty," +
                    "ingredients,instructions,tips,allergens,storage_notes",

        @Query("is_published")
        published: String = "eq.true",

        @Query("order")
        order: String = "title.asc"

    ): List<HealthyMeal>
}
