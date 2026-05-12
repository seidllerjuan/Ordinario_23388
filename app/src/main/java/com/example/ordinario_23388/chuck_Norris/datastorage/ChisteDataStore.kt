package com.example.ordinario_23388.chuck_Norris.datastorage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "chiste_prefs")

object ChisteDataStore {
    private val CHISTE_KEY = stringPreferencesKey("chiste_guardado")

    suspend fun guardarChiste(context: Context, chiste: String) {
        context.dataStore.edit { preferences ->
            preferences[CHISTE_KEY] = chiste
        }
    }


    fun leerChiste(context: Context): Flow<String> {
        return context.dataStore.data.map { preferences ->
            preferences[CHISTE_KEY] ?: ""
        }
    }
}
