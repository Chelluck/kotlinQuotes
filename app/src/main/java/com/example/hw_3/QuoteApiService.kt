package com.example.hw_3

import retrofit2.Response
import retrofit2.http.GET

interface QuoteApiService {
    @GET("quote")
    suspend fun getRandomQuote(): Response<QuoteResponse>
}

data class QuoteResponse(
    val author: String,
    val quote: String
)