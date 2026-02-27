package net.softglobe.todolistincompose

import kotlinx.coroutines.flow.Flow

class TodoRepository(private val dao : TodoDao) {

    val todoItemsList = dao.getAllTodos()


    suspend fun upsertTodoItem(todoItem: TodoItem) {
        dao.upsertTodoItem(todoItem)
    }

    suspend fun deleteTodoItem(todoItem: TodoItem) {
        dao.deleteTodoItem(todoItem)
    }
}