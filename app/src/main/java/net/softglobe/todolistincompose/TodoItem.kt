package net.softglobe.todolistincompose

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "todos")
data class TodoItem(
    @PrimaryKey(autoGenerate = true)
    val id : Int? = null,
    val todoTitle : String,
    val isCompleted : Boolean = false
)
