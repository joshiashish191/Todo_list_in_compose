package net.softglobe.todolistincompose

data class TodoItem(
    val id : Long,
    val todoTitle : String,
    val isCompleted : Boolean = false
)
