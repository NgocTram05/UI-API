package com.example.smarttasks.data.model

data class TasksResponse(
    val isSuccess: Boolean,
    val message: String,
    val data: List<Task>
)