package net.softglobe.todolistincompose

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TodoItem::class], version = 1)
abstract class TodoItemsDatabase : RoomDatabase() {
    abstract fun todoDao() : TodoDao
}