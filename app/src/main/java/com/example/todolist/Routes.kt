package com.example.todolist

object Routes {
    const val LIST = "list"
    const val DETAIL = "detail/{todoId}"
    fun detail(todoId: Int) = "detail/$todoId"
}