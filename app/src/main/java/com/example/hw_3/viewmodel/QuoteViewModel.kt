package com.example.hw_3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hw_3.data.LocalQuote
import com.example.hw_3.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class QuoteUiState {
    object Loading : QuoteUiState()
    data class Success(val quotes: List<LocalQuote>) : QuoteUiState()
    data class Error(val message: String) : QuoteUiState()
}

class QuoteViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<QuoteUiState>(QuoteUiState.Loading)
    val uiState: StateFlow<QuoteUiState> = _uiState

    init {
        loadQuotesFromNetwork()
    }

    fun loadQuotesFromNetwork(count: Int = 10) {
        viewModelScope.launch {
            _uiState.value = QuoteUiState.Loading
            val quotes = mutableListOf<LocalQuote>()

            repeat(count) { index ->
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
                    // пропускаем ошибку
                }
            }

            if (quotes.isNotEmpty()) {
                _uiState.value = QuoteUiState.Success(quotes)
            } else {
                _uiState.value = QuoteUiState.Error("Не удалось загрузить цитаты")
            }
        }
    }

    fun retry() {
        loadQuotesFromNetwork()
    }
}