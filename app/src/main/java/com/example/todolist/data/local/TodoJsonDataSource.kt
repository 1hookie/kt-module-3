package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import java.io.Reader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(private val context: Context) {
    suspend fun getTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        context.assets.open("todos.json").bufferedReader(Charsets.UTF_8).use(::readTodoJson)
    }
}

internal fun readTodoJson(reader: Reader): List<TodoItemDto> {
    val listType = object : TypeToken<List<TodoItemDto>>() {}.type
    return Gson().fromJson<List<TodoItemDto>>(reader, listType)
        ?: throw JsonParseException("В todos.json ожидался массив задач")
}
