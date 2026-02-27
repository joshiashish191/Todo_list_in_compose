package net.softglobe.todolistincompose

import android.app.Application
import androidx.room.Room

class TodoApp : Application() {
    val database by lazy {
        Room.databaseBuilder(
            this,
            TodoItemsDatabase::class.java,
            "todoItems.db").build()
    }

    val repository : TodoRepository by lazy {
        TodoRepository(database.todoDao())
    }
}