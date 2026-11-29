package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.theme.ModuleTheme

@Composable
fun ThemeScreen() {
    val systemDark = isSystemInDarkTheme()
    var dark by rememberSaveable { mutableStateOf(systemDark) }
    ModuleTheme(darkTheme = dark) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Тёмная палитра")
                    Switch(checked = dark, onCheckedChange = { dark = it })
                }

                Text("Manrope", style = MaterialTheme.typography.headlineSmall)
                Text("Пример заголовка и основного текста")

                val shapes = MaterialTheme.shapes
                val colors = MaterialTheme.colorScheme
                listOf(
                    Triple("Малая форма · 6 dp", shapes.small, colors.primaryContainer),
                    Triple("Средняя форма · 14 dp", shapes.medium, colors.secondaryContainer),
                    Triple("Большая форма · 26 dp", shapes.large, colors.tertiaryContainer)
                ).forEach { (label, shape, color) ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = shape,
                        colors = CardDefaults.cardColors(containerColor = color)
                    ) {
                        Text(label, modifier = Modifier.padding(20.dp))
                    }
                }
            }
        }
    }
}
