package com.example.todolist.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.AdaptiveScreen
import com.example.todolist.presentation.ui.screen.CardListScreen
import com.example.todolist.presentation.ui.screen.CounterScreen
import com.example.todolist.presentation.ui.screen.ThemeScreen
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

private const val Menu = "menu"
private const val Cards = "cards"
private const val Theme = "theme"
private const val Lifecycle = "lifecycle"
private const val Counter = "counter"
private const val Home = "Home"
private const val Details = "Details"
private const val Adaptive = "adaptive"
private const val TodoList = "todos"
private const val TodoDetail = "todos/{todoId}"

private val titles = mapOf(
    Menu to "Практические работы модуля 3",
    Cards to "1 · Список карточек",
    Theme to "2 · Тема приложения",
    Lifecycle to "3 · Жизненный цикл",
    Counter to "4 · Счётчик",
    Home to "5 · Home",
    Details to "5 · Details",
    Adaptive to "6 · Адаптивный интерфейс",
    TodoList to "7 · Список задач",
    TodoDetail to "7 · Детали задачи"
)
private val practiceRoutes = listOf(Cards, Theme, Lifecycle, Counter, Home, Adaptive, TodoList)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleNavHost(widthClass: WindowWidthSizeClass, todos: TodoViewModel) {
    val navController = rememberNavController()
    val entry by navController.currentBackStackEntryAsState()
    val route = entry?.destination?.route ?: Menu

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titles.getValue(route)) },
                navigationIcon = {
                    if (route != Menu && route != TodoDetail) {
                        TextButton(onClick = { navController.navigateUp() }) { Text("Назад") }
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Menu,
            modifier = Modifier.padding(padding).fillMaxSize()
        ) {
            composable(Menu) {
                PracticeMenu(onSelect = { navController.navigate(it) })
            }
            composable(Cards) { CardListScreen() }
            composable(Theme) { ThemeScreen() }
            composable(Lifecycle) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Фильтр Logcat · tag:Module3Lifecycle")
                    Text("Сверните приложение, вернитесь в него и поверните экран.")
                }
            }
            composable(Counter) { CounterScreen() }
            composable(Home) {
                Button(
                    modifier = Modifier.padding(20.dp),
                    onClick = { navController.navigate(Details) }
                ) { Text("Открыть Details") }
            }
            composable(Details) {
                Text("Вы на экране Details. Сюда можно перейти с Home.", Modifier.padding(20.dp))
            }
            composable(Adaptive) { AdaptiveScreen(widthClass) }

            composable(TodoList) {
                val state by todos.uiState.collectAsStateWithLifecycle()
                TodoListScreen(
                    state = state,
                    onOpen = { id -> navController.navigate("todos/" + id) },
                    onToggle = todos::toggleTodo,
                    onRetry = todos::loadTodos
                )
            }

            composable(
                route = TodoDetail,
                arguments = listOf(navArgument("todoId") { type = NavType.IntType })
            ) { todoEntry ->
                val state by todos.uiState.collectAsStateWithLifecycle()
                val id = requireNotNull(todoEntry.arguments).getInt("todoId")
                TodoDetailScreen(
                    item = state.items.firstOrNull { it.id == id },
                    isLoading = state.isLoading,
                    error = state.error,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun PracticeMenu(onSelect: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("practiceMenu"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(practiceRoutes, key = { it }) { route ->
            Button(onClick = { onSelect(route) }, modifier = Modifier.fillMaxWidth()) {
                Text(titles.getValue(route))
            }
        }
        item { Text("8 · Unit- и UI-тесты запускаются из Android Studio.") }
    }
}
