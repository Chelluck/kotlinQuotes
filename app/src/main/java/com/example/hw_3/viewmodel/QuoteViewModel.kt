package com.example.hw_3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hw_3.data.MockData
import com.example.hw_3.data.Quote
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QuoteViewModel : ViewModel() {
    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadMockQuotes()
    }

    private fun loadMockQuotes() {
        viewModelScope.launch {
            _isLoading.value = true
            delay(500)
            _quotes.value = MockData.quotes
            _isLoading.value = false
        }
    }

    fun getQuoteById(id: Int): Quote? {
        return _quotes.value.find { it.id == id }
    }
}