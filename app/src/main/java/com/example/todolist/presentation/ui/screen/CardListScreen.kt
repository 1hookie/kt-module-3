package com.example.todolist.presentation.ui.screen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class ListCard(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageResource: Int
)

private val cards = listOf(
    ListCard(1, "Телескоп", "Прибор для наблюдения далёких объектов.", R.drawable.ic_telescope),
    ListCard(2, "Сатурн", "Газовый гигант с хорошо заметными кольцами.", R.drawable.ic_planet),
    ListCard(3, "Ракета", "Выводит полезную нагрузку на орбиту.", R.drawable.ic_rocket),
    ListCard(4, "Луна", "Естественный спутник Земли.", R.drawable.ic_moon),
    ListCard(5, "Обсерватория", "Место для систематических наблюдений неба.", R.drawable.ic_telescope),
    ListCard(6, "Юпитер", "Самая большая планета Солнечной системы.", R.drawable.ic_planet),
    ListCard(7, "Зонд", "Автоматический аппарат для исследования космоса.", R.drawable.ic_rocket),
    ListCard(8, "Затмение", "Происходит, когда одно тело закрывает другое.", R.drawable.ic_moon),
    ListCard(9, "Спектр", "Помогает определить состав звезды.", R.drawable.ic_telescope),
    ListCard(10, "Экзопланета", "Планета за пределами Солнечной системы.", R.drawable.ic_planet)
)

@Composable
fun CardListScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(cards, key = { it.id }) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(item.imageResource),
                        contentDescription = null,
                        modifier = Modifier.size(64.dp).clip(MaterialTheme.shapes.small)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.title, style = MaterialTheme.typography.titleLarge)
                        Text(item.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
