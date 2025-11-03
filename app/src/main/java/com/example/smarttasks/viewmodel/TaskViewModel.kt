package com.example.smarttasks.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttasks.data.model.Task
import com.example.smarttasks.data.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {
    private val repository = TaskRepository()

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks = _tasks.asStateFlow()

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask = _selectedTask.asStateFlow()

    init {
        getAllTasks()
    }

    fun getAllTasks() {
        viewModelScope.launch {
            _tasks.value = repository.getTasks()
        }
    }

    fun getTaskById(id: Int) {
        viewModelScope.launch {
            _selectedTask.value = repository.getTaskDetail(id)
        }
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch {
            val success = repository.deleteTask(id)
            if (success) getAllTasks()
        }
    }

    // *** THÊM HÀM NÀY VÀO ***
    fun clearSelectedTask() {
        _selectedTask.value = null
    }
}