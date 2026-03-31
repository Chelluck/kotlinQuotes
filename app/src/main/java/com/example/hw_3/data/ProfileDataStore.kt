package com.example.hw_3.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "profile")

data class ProfileData(
    val fullName: String = "",
    val resumeUrl: String = "",
    val avatarUri: String = ""
)

class ProfileDataStore(context: Context) {
    private val dataStore = context.dataStore

    companion object {
        val FULL_NAME_KEY = stringPreferencesKey("full_name")
        val RESUME_URL_KEY = stringPreferencesKey("resume_url")
        val AVATAR_URI_KEY = stringPreferencesKey("avatar_uri")
    }

    val profileFlow: Flow<ProfileData> = dataStore.data.map { preferences ->
        ProfileData(
            fullName = preferences[FULL_NAME_KEY] ?: "",
            resumeUrl = preferences[RESUME_URL_KEY] ?: "",
            avatarUri = preferences[AVATAR_URI_KEY] ?: ""
        )
    }

    suspend fun saveProfile(profile: ProfileData) {
        dataStore.edit { preferences ->
            preferences[FULL_NAME_KEY] = profile.fullName
            preferences[RESUME_URL_KEY] = profile.resumeUrl
            preferences[AVATAR_URI_KEY] = profile.avatarUri
        }
    }
}