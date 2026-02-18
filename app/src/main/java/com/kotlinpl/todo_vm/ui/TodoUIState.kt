package com.kotlinpl.todo_vm.ui

import com.kotlinpl.todo_vm.Task

data class TodoUIState(
    var tasks: List<Task> = listOf(),
    var error: String? = null,
    var isLoading: Boolean = false
)
