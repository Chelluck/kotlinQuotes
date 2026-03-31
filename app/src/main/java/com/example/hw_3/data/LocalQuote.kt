package com.example.hw_3.data

data class LocalQuote(
    val id: Int,
    val quote: String,
    val author: String,
    val season: Int? = null,
    val episode: Int? = null,
    val rating: Double = 4.5
)