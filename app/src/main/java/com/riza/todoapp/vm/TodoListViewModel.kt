package com.riza.todoapp.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.riza.todoapp.data.TodoRepository
import com.riza.todoapp.model.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TodoListState(
    val loading: Boolean = false,
    val data: List<Todo> = emptyList(),
    val error: String? = null,
    val selectedId: Int? = null
)

class TodoListViewModel(
    private val repo: TodoRepository = TodoRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(TodoListState(loading = true))
    val state: StateFlow<TodoListState> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, error = null)
            repo.fetchTodos()
                .onSuccess { _state.value = _state.value.copy(loading = false, data = it) }
                .onFailure { _state.value = _state.value.copy(loading = false, error = it.message) }
        }
    }


    fun select(id: Int) {
        _state.value = _state.value.copy(selectedId = id)
    }
}