package com.example.hw_3.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_quotes")
data class FavoriteQuote(
    @PrimaryKey
    val id: Int,
    val quote: String,
    val author: String
)