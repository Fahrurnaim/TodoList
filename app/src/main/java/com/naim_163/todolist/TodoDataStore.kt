package com.naim_163.todolist

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("todo_prefs")

object TodoDataStore {
    private val TODO_KEY = stringPreferencesKey("todo_list")

    suspend fun saveTodoList(context: Context, list: List<TodoItem>) {
        val json = Gson().toJson(list)
        context.dataStore.edit { prefs ->
            prefs[TODO_KEY] = json
        }
    }

    suspend fun loadTodoList(context: Context): List<TodoItem> {
        val json = context.dataStore.data.map { prefs ->
            prefs[TODO_KEY] ?: "[]"
        }.first()
        val type = object : TypeToken<List<TodoItem>>() {}.type
        return Gson().fromJson(json, type)
    }
}
