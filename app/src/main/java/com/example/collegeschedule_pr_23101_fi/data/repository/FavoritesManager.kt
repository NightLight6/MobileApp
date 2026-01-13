package com.example.collegeschedule_pr_23101_fi.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "favorites")

class FavoritesManager(private val context: Context) {

    private val FAVORITES_KEY = stringSetPreferencesKey("favorite_groups")

    suspend fun addToFavorites(group: String) {
        context.dataStore.edit { prefs ->
            val set = prefs[FAVORITES_KEY] ?: mutableSetOf()
            prefs[FAVORITES_KEY] = set + group
        }
    }

    suspend fun removeFromFavorites(group: String) {
        context.dataStore.edit { prefs ->
            val set = prefs[FAVORITES_KEY]?.toMutableSet() ?: mutableSetOf()
            set.remove(group)
            prefs[FAVORITES_KEY] = set
        }
    }

    suspend fun getFavorites(): Set<String> {
        return context.dataStore.data.first()[FAVORITES_KEY] ?: emptySet()
    }
}