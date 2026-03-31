package com.example.hw_3.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferencesManager(context: Context) {
    private val dataStore = context.dataStore

    companion object {
        val AUTHOR_FILTER_KEY = stringPreferencesKey("author_filter")
    }

    val authorFilterFlow: Flow<String> = dataStore.data
        .map { preferences ->
            preferences[AUTHOR_FILTER_KEY] ?: ""
        }

    suspend fun saveAuthorFilter(author: String) {
        dataStore.edit { preferences ->
            preferences[AUTHOR_FILTER_KEY] = author
        }
    }
}