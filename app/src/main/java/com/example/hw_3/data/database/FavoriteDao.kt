package com.example.hw_3.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(quote: FavoriteQuote)

    @Query("DELETE FROM favorite_quotes WHERE id = :quoteId")
    suspend fun delete(quoteId: Int)

    @Query("SELECT * FROM favorite_quotes")
    suspend fun getAll(): List<FavoriteQuote>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_quotes WHERE id = :quoteId)")
    suspend fun isFavorite(quoteId: Int): Boolean
}