package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(
    item: TodoItem?,
    isLoading: Boolean,
    error: String?,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(20.dp).testTag("todoDetail"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when {
            isLoading -> CircularProgressIndicator()
            error != null -> Text(error)
            item == null -> Text("Задача не найдена")
            else -> {
                Text(item.title, style = MaterialTheme.typography.headlineSmall)
                Text(item.description)
                val status = if (item.isCompleted) "Выполнена" else "Не выполнена"
                Text(status, style = MaterialTheme.typography.labelLarge)
            }
        }
        Button(onClick = onBack) { Text("Назад") }
    }
}
