package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class Topic(val title: String, val description: String)
private val topics = listOf(
    Topic("Телефон", "В узком окне список и детали идут друг за другом."),
    Topic("Планшет", "В широком окне слева остаётся список, справа видны детали."),
    Topic("Складное устройство", "При изменении ширины окна выбранная тема сохраняется.")
)

@Composable
fun AdaptiveScreen(widthClass: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableIntStateOf(0) }

    when (widthClass) {
        WindowWidthSizeClass.Compact -> Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TopicList(selected, { selected = it }, Modifier.fillMaxWidth())
            TopicDetail(topics[selected], Modifier.fillMaxWidth())
        }

        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TopicList(
                selected = selected,
                onSelect = { selected = it },
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())
            )
            Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                TopicDetail(topics[selected], Modifier.fillMaxWidth())
            }
        }

        else -> error("Неизвестный класс ширины окна")
    }
}

@Composable
private fun TopicList(selected: Int, onSelect: (Int) -> Unit, modifier: Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Форм-факторы", style = MaterialTheme.typography.titleLarge)
        topics.forEachIndexed { index, topic ->
            FilterChip(
                selected = index == selected,
                onClick = { onSelect(index) },
                label = { Text(topic.title) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun TopicDetail(topic: Topic, modifier: Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(topic.title, style = MaterialTheme.typography.titleLarge)
            Text(topic.description)
        }
    }
}
