package com.marubet

import retrofit2.http.GET
import retrofit2.http.Query

interface OddsApi {

    @GET("v4/sports/soccer/odds/")
    suspend fun getOdds(
        @Query("apiKey") apiKey: String,
        @Query("regions") regions: String = "eu",
        @Query("markets") markets: String = "h2h"
    ): Any
}