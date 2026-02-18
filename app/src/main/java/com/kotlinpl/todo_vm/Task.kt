package com.kotlinpl.todo_vm

data class Task(
    val id: Int = (0..10000).random(),
    val title: String,
    val isCompleted: Boolean = false
)

