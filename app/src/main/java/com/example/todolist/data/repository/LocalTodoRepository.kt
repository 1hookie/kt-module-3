package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class LocalTodoRepository(
    private val loadInitialTodos: suspend () -> List<TodoItemDto>
) : TodoRepository {
    private val mutex = Mutex()
    private var cachedTodos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        getOrLoad().toList()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cachedTodos = getOrLoad().map { item ->
                if (item.id == id) item.copy(isCompleted = !item.isCompleted) else item
            }
        }
    }

    private suspend fun getOrLoad(): List<TodoItem> {
        return cachedTodos ?: loadInitialTodos().map(TodoItemDto::toDomain).also {
            cachedTodos = it
        }
    }
}
