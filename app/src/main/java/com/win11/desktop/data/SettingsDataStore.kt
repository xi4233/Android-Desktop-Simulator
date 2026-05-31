package com.win11.desktop.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "win11_settings")

enum class WallpaperType { BING, LOCAL, SOLID }

class SettingsDataStore(private val context: Context) {

    private val wallpaperTypeKey = stringPreferencesKey("wallpaper_type")
    private val solidColorIndexKey = intPreferencesKey("solid_color_index")
    private val lastBingDateKey = stringPreferencesKey("last_bing_date")
    private val localUriKey = stringPreferencesKey("local_uri")

    val wallpaperType: Flow<WallpaperType> = context.dataStore.data.map { prefs ->
        val name = prefs[wallpaperTypeKey] ?: WallpaperType.BING.name
        try { WallpaperType.valueOf(name) } catch (_: Exception) { WallpaperType.BING }
    }

    val solidColorIndex: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[solidColorIndexKey] ?: 0
    }

    val lastBingDate: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[lastBingDateKey] ?: ""
    }

    val localUri: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[localUriKey] ?: ""
    }

    suspend fun setWallpaperType(type: WallpaperType) {
        context.dataStore.edit { prefs ->
            prefs[wallpaperTypeKey] = type.name
        }
    }

    suspend fun setSolidColorIndex(index: Int) {
        context.dataStore.edit { prefs ->
            prefs[solidColorIndexKey] = index
        }
    }

    suspend fun setLastBingDate(date: String) {
        context.dataStore.edit { prefs ->
            prefs[lastBingDateKey] = date
        }
    }

    suspend fun setLocalUri(uri: String) {
        context.dataStore.edit { prefs ->
            prefs[localUriKey] = uri
        }
    }
}
