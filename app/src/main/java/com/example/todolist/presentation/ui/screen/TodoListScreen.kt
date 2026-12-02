package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.todolist.Routes
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoListScreen(
    navController: NavHostController,
    todos: List<TodoItem>,
    onToggle: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(todos) { todo ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(Routes.detail(todo.id)) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.isCompleted,
                        onCheckedChange = { onToggle(todo.id) }
                    )
                    Column(modifier = Modifier.padding(start = 8.dp)) {
                        Text(text = todo.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = todo.description, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}