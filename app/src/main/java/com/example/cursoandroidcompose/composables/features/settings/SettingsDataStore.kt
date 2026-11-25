package com.example.cursoandroidcompose.composables.features.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

//Definir la base de datos de preferencias: settings
val Context.datastore by preferencesDataStore(name="settings")

//Crear claves que se guardarán en la base de datos
private object PreferencesKey{
    val NOTIFICATIONS= booleanPreferencesKey(name="notifications")

}
