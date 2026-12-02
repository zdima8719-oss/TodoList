package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    // Передаем контекст во ViewModel
                    val viewModel: TodoViewModel = viewModel(
                        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                                return TodoViewModel(applicationContext) as T
                            }
                        }
                    )
                    val todos by viewModel.todos.collectAsState()

                    NavHost(navController = navController, startDestination = Routes.LIST) {
                        composable(Routes.LIST) {
                            TodoListScreen(
                                navController = navController,
                                todos = todos,
                                onToggle = { id -> viewModel.onToggle(id) }
                            )
                        }
                        composable(Routes.DETAIL) { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("todoId")?.toIntOrNull()
                            val todo = todos.find { it.id == id }
                            TodoDetailScreen(
                                todo = todo,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}