package com.example.todolist.data.repository

import android.content.Context
import android.util.Log
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(context: Context) : TodoRepository {

    private val dataSource = TodoJsonDataSource(context)

    // Временное хранилище в памяти, чтобы чекбоксы работали
    private val localCache = mutableListOf<TodoItem>()

    override suspend fun getTodos(): List<TodoItem> {
        if (localCache.isEmpty()) {
            Log.d("dataSource", dataSource.toString())
            val dtos = dataSource.getTodos()
            Log.d("dtos", dtos.toString())
            // Превращаем DTO в чистые модели
            localCache.addAll(dtos.map {
                TodoItem(it.id, it.title, it.description, it.isCompleted)
            })
        }
        return localCache.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val index = localCache.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = localCache[index]
            
            localCache[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}