package com.example.rania_p3.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    const val BASE_URL = "https://eaptvyoqyakrdoionjvi.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_xlpL1B4V65xauTZV_iLQHg_LQrpZkfB"

    val service: HealthyMealApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(HealthyMealApiService::class.java)
    }
}
