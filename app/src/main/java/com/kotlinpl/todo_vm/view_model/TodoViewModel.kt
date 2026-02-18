package com.kotlinpl.todo_vm.view_model

import androidx.lifecycle.ViewModel
import com.kotlinpl.todo_vm.Task
import com.kotlinpl.todo_vm.ui.TodoUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

/**
 * Encargada de gestionar el estado
 * de las tareas pendientes
 *
 * y de proveer mecanismos para actualizarla de forma
 * segura
 */
class TodoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUIState())
    val uiState: StateFlow<TodoUIState> = _uiState

    fun onAddTask(task: Task) {
        _uiState.update { currentUiState ->
//            val updated: MutableList<Task> = mutableListOf<Task>()
//            updated.addAll(currentUiState.tasks)
//
//            updated.add(task)

            currentUiState.copy(
                tasks = currentUiState.tasks + task
            )
        }
    }

    fun onToggleTaskState(id: Int) {
        _uiState.update { currentUiState ->
//            val currentTask = currentUiState.tasks.find { it.id == id }
//            val taskIndex = currentUiState.tasks.indexOf(currentTask!!)
//
//            val updatedList = currentUiState.tasks.toMutableList()
//            updatedList[taskIndex] = Task(
//                id = id,
//                title = currentTask.title,
//                isCompleted = !currentTask.isCompleted
//            )

            currentUiState.copy(
                tasks = currentUiState.tasks.map { task ->
                    if (task.id == id) {
                        task.copy(isCompleted = !task.isCompleted)
                    } else task
                }
            )
        }
    }
}