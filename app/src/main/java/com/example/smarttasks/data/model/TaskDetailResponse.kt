package com.example.smarttasks.data.model

data class TaskDetailResponse(
    val isSuccess: Boolean,
    val message: String,
    val data: Task
)