package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Before
    fun openTodoList() {
        val menuItem = "7 · Список задач"
        compose.onNodeWithTag("practiceMenu").performScrollToNode(hasText(menuItem))
        compose.onNodeWithText(menuItem).performClick()
        compose.waitUntil(timeoutMillis = 5_000) {
            compose.onAllNodesWithTag("todoList").fetchSemanticsNodes().size == 1
        }
    }

    @Test
    fun displaysAllThreeTasksFromJson() {
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach { title ->
            compose.onNodeWithTag("todoList").performScrollToNode(hasText(title))
            compose.onNodeWithText(title).assertIsDisplayed()
        }
    }

    @Test
    fun checkboxTogglesStatus() {
        val checkbox = compose.onNodeWithTag("todoCheckbox_1")
        checkbox.assertIsOff().performClick().assertIsOn()
        checkbox.performClick().assertIsOff()
    }

    @Test
    fun opensDetailsAndReturnsToList() {
        compose.onNodeWithText("Купить молоко").performClick()

        compose.onNodeWithTag("todoDetail").assertIsDisplayed()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithText("Не выполнена").assertIsDisplayed()

        compose.onNodeWithText("Назад").performClick()

        compose.onNodeWithTag("todoList").assertIsDisplayed()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
    }
}
