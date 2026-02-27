package net.softglobe.todolistincompose

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(
    val repository: TodoRepository
) : ViewModel() {
    private val _todoItemList = MutableStateFlow<List<TodoItem>>(emptyList())
    val todoItemList : StateFlow<List<TodoItem>> =
        repository.todoItemsList.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun upsertTodoItem(todoItem: TodoItem) {
        viewModelScope.launch {
            repository.upsertTodoItem(todoItem)
        }
    }

    fun deleteTodo(todoItem : TodoItem) {
        viewModelScope.launch {
            repository.deleteTodoItem(todoItem)
        }
    }
}