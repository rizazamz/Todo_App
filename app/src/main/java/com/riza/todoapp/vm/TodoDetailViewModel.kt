package com.riza.todoapp.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.riza.todoapp.data.TodoRepository
import com.riza.todoapp.model.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TodoDetailState(
    val loading: Boolean = false,
    val data: Todo? = null,
    val error: String? = null
)


class TodoDetailViewModel(
    private val repo: TodoRepository = TodoRepository()
) : ViewModel() {


    private val _state = MutableStateFlow(TodoDetailState())
    val state: StateFlow<TodoDetailState> = _state


    fun load(id: Int) {
        viewModelScope.launch {
            _state.value = TodoDetailState(loading = true)
            repo.fetchTodoDetail(id)
                .onSuccess { _state.value = TodoDetailState(data = it) }
                .onFailure { _state.value = TodoDetailState(error = it.message) }
        }
    }
}