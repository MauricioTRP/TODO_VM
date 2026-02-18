package com.kotlinpl.todo_vm.ui.composables

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.tooling.preview.Preview
import com.kotlinpl.todo_vm.Task

@Composable
fun TasksList(
    tasks: List<Task>,
    onToggleItemState: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(tasks) { task ->
            TaskComposable(
                task,
                onClick = {
                    onToggleItemState(task.id)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TasksListPreview() {
    val tasks = listOf<Task>(
        Task(id= 1, title= "First Task",  isCompleted = true),
        Task(id= 2, title= "2nd Task",  isCompleted = false),
        Task(id= 3, title= "3rd Task",  isCompleted = true),
        Task(id= 4, title= "4th Task",  isCompleted = false),
        Task(id= 5, title= "5th Task",  isCompleted = false),
        Task(id= 6, title= "6th Task",  isCompleted = true),
    )

    TasksList(tasks, {})
}