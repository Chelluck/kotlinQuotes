package com.example.hw_3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.hw_3.RetrofitClient
import com.example.hw_3.data.LocalQuote
import com.example.hw_3.data.PreferencesManager
import com.example.hw_3.data.database.FavoriteDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

sealed class QuoteUiState {
    object Loading : QuoteUiState()
    data class Success(val quotes: List<LocalQuote>) : QuoteUiState()
    data class Error(val message: String) : QuoteUiState()
}

class QuoteViewModel(application: Application) : AndroidViewModel(application) {

    private val preferencesManager = PreferencesManager(application)
    private val favoriteDao = FavoriteDatabase.getInstance(application).favoriteDao()

    private val _uiState = MutableStateFlow<QuoteUiState>(QuoteUiState.Loading)
    val uiState: StateFlow<QuoteUiState> = _uiState

    private val allQuotes = mutableListOf<LocalQuote>()

    init {
        viewModelScope.launch {
            val currentFilter = preferencesManager.authorFilterFlow.first()
            applyFilter(currentFilter)
        }

        viewModelScope.launch {
            preferencesManager.authorFilterFlow.collect { filter ->
                applyFilter(filter)
            }
        }

        loadQuotesFromNetwork()
    }

    private fun applyFilter(authorFilter: String) {
        val filtered = if (authorFilter.isBlank()) {
            allQuotes
        } else {
            allQuotes.filter { it.author.contains(authorFilter, ignoreCase = true) }
        }
        _uiState.value = QuoteUiState.Success(filtered)
    }

    fun loadQuotesFromNetwork(count: Int = 10) {
        viewModelScope.launch {
            _uiState.value = QuoteUiState.Loading
            val quotes = mutableListOf<LocalQuote>()

            for (index in 0 until count) {
                try {
                    val response = RetrofitClient.quoteApiService.getRandomQuote()
                    if (response.isSuccessful) {
                        val body = response.body()
                        if (body != null) {
                            quotes.add(
                                LocalQuote(
                                    id = index,
                                    quote = body.quote,
                                    author = body.author
                                )
                            )
                        }
                    }
                } catch (e: Exception) {
                    // пропускаем
                }
            }

            if (quotes.isNotEmpty()) {
                allQuotes.clear()
                allQuotes.addAll(quotes)
                val currentFilter = preferencesManager.authorFilterFlow.first()
                applyFilter(currentFilter)
            } else {
                _uiState.value = QuoteUiState.Error("Не удалось загрузить цитаты")
            }
        }
    }

    fun saveAuthorFilter(author: String) {
        viewModelScope.launch {
            preferencesManager.saveAuthorFilter(author)
        }
    }

    fun addToFavorites(quote: LocalQuote) {
        viewModelScope.launch {
            favoriteDao.insert(
                com.example.hw_3.data.database.FavoriteQuote(
                    id = quote.id,
                    quote = quote.quote,
                    author = quote.author
                )
            )
        }
    }

    fun removeFromFavorites(quoteId: Int) {
        viewModelScope.launch {
            favoriteDao.delete(quoteId)
        }
    }

    suspend fun isFavorite(quoteId: Int): Boolean {
        return favoriteDao.isFavorite(quoteId)
    }

    fun retry() {
        loadQuotesFromNetwork()
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return QuoteViewModel(application) as T
        }
    }
}