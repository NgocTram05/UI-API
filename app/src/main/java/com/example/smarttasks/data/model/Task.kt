package com.example.smarttasks.data.model

data class Task(
    val id: Int,
    val title: String,
    val description: String?, // Có thể null
    val status: String,
    val priority: String?, // Có thể null
    val category: String?, // Có thể null
    val dueDate: String,
    val createdAt: String,
    val updatedAt: String,
    val subtasks: List<Subtask>,
    val attachments: List<Attachment>,
    val reminders: List<Reminder>
)