package com.kotlinpl.todo_vm.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kotlinpl.todo_vm.Task

@Composable
fun TaskComposable(
    task: Task,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clickable(
                onClick = onClick
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Title
        Text(
            text = task.title
        )

        // Icon
        Icon(
            imageVector = if (task.isCompleted)  Icons.Default.Done else Icons.Default.Close,
            contentDescription = if(task.isCompleted) "Completed Task Icon" else "Incomplete Task Icon",
            modifier = Modifier.padding(start = 4.dp),
            tint = if (task.isCompleted) Color.Green else Color.Red
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TaskComposablePreview() {
    val task = Task(
        id = 1,
        title = "My fist task",
        isCompleted = true
    )

    TaskComposable(task, {})
}
