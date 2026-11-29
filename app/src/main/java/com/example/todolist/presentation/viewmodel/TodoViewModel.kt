package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.google.gson.JsonParseException
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TodoUiState(
    val items: List<TodoItem> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {
    private val mutableUiState = MutableStateFlow(TodoUiState())
    val uiState = mutableUiState.asStateFlow()
    private var loading: Job? = null

    init {
        loadTodos()
    }

    fun loadTodos() {
        if (loading?.isActive == true) return

        loading = viewModelScope.launch {
            mutableUiState.update { it.copy(isLoading = true, error = null) }
            mutableUiState.value = try {
                TodoUiState(items = getTodos(), isLoading = false)
            } catch (_: IOException) {
                TodoUiState(isLoading = false, error = "Не удалось прочитать todos.json")
            } catch (_: JsonParseException) {
                TodoUiState(isLoading = false, error = "Проверьте формат todos.json")
            }
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            val updatedTodos = getTodos()
            mutableUiState.update { it.copy(items = updatedTodos) }
        }
    }
}
