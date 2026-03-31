package com.example.hw_3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.hw_3.data.PreferencesManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _authorFilter = MutableStateFlow("")
    val authorFilter: StateFlow<String> = _authorFilter.asStateFlow()

    init {
        viewModelScope.launch {
            preferencesManager.authorFilterFlow.collect { author ->
                _authorFilter.value = author
            }
        }
    }

    fun saveAuthorFilter(author: String) {
        viewModelScope.launch {
            preferencesManager.saveAuthorFilter(author)
        }
    }

    class Factory(private val preferencesManager: PreferencesManager) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SettingsViewModel(preferencesManager) as T
        }
    }
}