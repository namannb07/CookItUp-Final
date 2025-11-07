package com.naman.cookitup.api

import com.naman.cookitup.data.TheMealDBResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TheMealDBApiService {
    @GET("search.php")
    suspend fun searchMeals(@Query("s") mealName: String): Response<TheMealDBResponse>
    
    @GET("lookup.php")
    suspend fun getMealById(@Query("i") mealId: String): Response<TheMealDBResponse>
}

