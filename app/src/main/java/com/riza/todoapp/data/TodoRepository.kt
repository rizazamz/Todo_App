package com.riza.todoapp.data

import com.riza.todoapp.data.remote.RetrofitClient
import com.riza.todoapp.model.Todo


class TodoRepository {
    private val api = RetrofitClient.api


    suspend fun fetchTodos(): Result<List<Todo>> = runCatching { api.getTodos() }
    suspend fun fetchTodoDetail(id: Int): Result<Todo> = runCatching { api.getTodoDetail(id) }
}