package com.kotlinpl.todo_vm.ui

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kotlinpl.todo_vm.Task
import com.kotlinpl.todo_vm.ui.composables.TaskInput
import com.kotlinpl.todo_vm.ui.composables.TasksList
import com.kotlinpl.todo_vm.view_model.TodoViewModel

@Composable
fun TodoScreen(
    modifier: Modifier = Modifier,
    viewModel: TodoViewModel = viewModel(),
) {
    // TODO: mover user input al ViewModel
    // TODO: Sanitizar el texto
    // TODO: Limpiar input después de agregar a la lista
    var newTaskInput by rememberSaveable() { mutableStateOf("") }
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
    ) {
        TaskInput(
            textInput = newTaskInput,
            onValueChange = { updatedInput ->  newTaskInput = updatedInput   }, // Mientras el usuario escribe la tarea
            onSubmit = {
                viewModel.onAddTask(Task(title= newTaskInput))
            }
        )

        TasksList(
            state.tasks,
            onToggleItemState = { id ->
                viewModel.onToggleTaskState(id)
            }
        )
    }


}

@Preview(showBackground = true)
@Composable
fun TodoScreenPreview() {
    TodoScreen()
}