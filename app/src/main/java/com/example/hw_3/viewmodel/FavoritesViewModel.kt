package com.example.hw_3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.hw_3.data.database.FavoriteDao
import com.example.hw_3.data.database.FavoriteQuote
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val favoriteDao: FavoriteDao
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<FavoriteQuote>>(emptyList())
    val favorites: StateFlow<List<FavoriteQuote>> = _favorites.asStateFlow()

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _favorites.value = favoriteDao.getAll()
        }
    }

    fun addToFavorites(quote: FavoriteQuote) {
        viewModelScope.launch {
            favoriteDao.insert(quote)
            loadFavorites() // обновляем список
        }
    }

    fun removeFromFavorites(quoteId: Int) {
        viewModelScope.launch {
            favoriteDao.delete(quoteId)
            loadFavorites() // обновляем список
        }
    }

    suspend fun isFavorite(quoteId: Int): Boolean {
        return favoriteDao.isFavorite(quoteId)
    }

    class Factory(private val favoriteDao: FavoriteDao) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return FavoritesViewModel(favoriteDao) as T
        }
    }
}