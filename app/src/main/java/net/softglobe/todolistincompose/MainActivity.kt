package net.softglobe.todolistincompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val todoItemList = remember {
                mutableStateListOf<TodoItem>(
                    TodoItem(
                        id = 1L,
                        todoTitle = "Task 1"
                    )
                )
            }

            var showAddTodoDialog by remember {
                mutableStateOf(false)
            }
            var showDeleteTodoDialog by remember {
                mutableStateOf(false)
            }
            var todoTitle by remember {
                mutableStateOf("")
            }
            var selectedTodoItem : TodoItem? = null

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = {
                            showAddTodoDialog = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Todo Item"
                        )
                    }
                }
            ) { innerPadding ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    itemsIndexed(todoItemList) { index, item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = item.isCompleted,
                                    onCheckedChange = { newValue ->
                                        val updatedItem = item.copy(isCompleted = newValue)
                                        val itemIndex = todoItemList.indexOfFirst { it.id == item.id }
                                        todoItemList[itemIndex] = updatedItem
                                    }
                                )
                                Text(item.todoTitle)
                            }

                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Edit Todo",
                                modifier = Modifier.clickable{
                                    selectedTodoItem = item
                                    showAddTodoDialog = true
                                    todoTitle = item.todoTitle
                                }
                            )

                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete Todo",
                                modifier = Modifier.clickable{
                                    selectedTodoItem = item
                                    showDeleteTodoDialog = true
                                }
                            )
                        }
                    }
                }

                if (showAddTodoDialog) {
                    AddTodoDialog(
                        onCancel = {
                            showAddTodoDialog = false
                            todoTitle = ""
                            selectedTodoItem = null
                        },
                        onTitleChanged = { newValue ->
                            todoTitle = newValue
                        },
                        onAddClicked = {
                            todoItemList.add(
                                TodoItem(
                                    id = System.currentTimeMillis(),
                                    todoTitle = todoTitle
                                )
                            )
                            showAddTodoDialog = false
                            todoTitle = ""
                            selectedTodoItem = null
                        },
                        todoTitle = todoTitle,
                        onEditClicked = {
                            selectedTodoItem?.let { todoItem ->
                                val updatedItem = todoItem.copy(todoTitle = todoTitle)
                                val itemIndex = todoItemList.indexOfFirst { it.id == todoItem.id }
                                todoItemList[itemIndex] = updatedItem
                            }
                            showAddTodoDialog = false
                            todoTitle = ""
                            selectedTodoItem = null
                        },
                        isAdd = selectedTodoItem == null
                    )
                }

                if (showDeleteTodoDialog) {
                    DeleteTodoDialog(
                        onCancel = {
                            showDeleteTodoDialog = false
                            selectedTodoItem = null
                        },
                        onDeleteClicked = {
                            selectedTodoItem?.let { todoItem ->
                                val itemIndex = todoItemList.indexOfFirst { it.id == todoItem.id }
                                todoItemList.removeAt(itemIndex)
                            }
                            showDeleteTodoDialog = false
                            selectedTodoItem = null
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AddTodoDialog(
    onCancel : () -> Unit,
    onTitleChanged : (String) -> Unit,
    onAddClicked : () -> Unit,
    onEditClicked : () -> Unit,
    todoTitle : String,
    isAdd : Boolean
) {
    AlertDialog(
        onDismissRequest = {
            onCancel()
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (isAdd) onAddClicked() else onEditClicked()
                }
            ) {
                Text(if (isAdd) "Add" else "Update")
            }
        },
        title = {
            Text(if (isAdd) "Add Todo" else "Edit Todo")
        },
        text = {
            OutlinedTextField(
                value = todoTitle,
                onValueChange = { newValue ->
                    onTitleChanged(newValue)
                },
                label = {
                    Text("Todo Title")
                }
            )
        }
    )
}

@Composable
fun DeleteTodoDialog(
    onCancel : () -> Unit,
    onDeleteClicked : () -> Unit,
) {
    AlertDialog(
        onDismissRequest = {
            onCancel()
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onDeleteClicked()
                }
            ) {
                Text("Delete")
            }
        },
        title = {
            Text("Delete Todo")
        },
        text = {
            Text("Do you want to delete this Todo item?")
        }
    )
}