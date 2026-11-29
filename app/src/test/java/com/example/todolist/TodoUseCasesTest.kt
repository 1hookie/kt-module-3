package com.example.todolist

import com.example.todolist.data.local.readTodoJson
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCasesTest {
    private val repository = LocalTodoRepository {
        requireNotNull(javaClass.getResourceAsStream("/todos.json"))
            .bufferedReader(Charsets.UTF_8).use(::readTodoJson)
    }

    @Test
    fun getTodosReturnsThreeTasks() = runTest {
        val todos = GetTodosUseCase(repository)()
        assertEquals(listOf(1, 2, 3), todos.map { it.id })
    }

    @Test
    fun toggleTodoChangesCompletionStatus() = runTest {
        val getTodos = GetTodosUseCase(repository)
        val toggleTodo = ToggleTodoUseCase(repository)
        val original = getTodos()
        assertFalse(original.first().isCompleted)

        toggleTodo(1)

        val updated = getTodos()
        assertTrue(updated.first().isCompleted)
        assertEquals(original.drop(1), updated.drop(1))

        toggleTodo(1)

        assertEquals(original, getTodos())
    }
}
