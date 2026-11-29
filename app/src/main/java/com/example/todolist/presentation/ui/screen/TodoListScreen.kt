package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.ui.component.TodoRow
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(
    state: TodoUiState,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit
) {
    when {
        state.isLoading -> CircularProgressIndicator(Modifier.padding(20.dp))
        state.error != null -> Column(Modifier.padding(20.dp)) {
            Text(state.error)
            Button(onClick = onRetry) { Text("Повторить") }
        }
        state.items.isEmpty() -> Text("Список задач пуст", Modifier.padding(20.dp))
        else -> LazyColumn(
            modifier = Modifier.fillMaxSize().testTag("todoList"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.items, key = { it.id }) { item ->
                TodoRow(
                    item = item,
                    onOpen = { onOpen(item.id) },
                    onToggle = { onToggle(item.id) }
                )
            }
        }
    }
}
