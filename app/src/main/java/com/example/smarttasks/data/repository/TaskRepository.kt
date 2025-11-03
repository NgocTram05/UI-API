package com.example.smarttasks.data.repository

import android.util.Log
import com.example.smarttasks.data.model.Task
import com.example.smarttasks.data.remote.RetrofitInstance

class TaskRepository {
    private val api = RetrofitInstance.api

    suspend fun getTasks(): List<Task> {
        return try {
            val response = api.getAllTasks()
            if (response.isSuccess) response.data else emptyList()
        } catch (e: Exception) {
            Log.e("TaskRepository", "getTasks failed", e)
            emptyList()
        }
    }

    suspend fun getTaskDetail(id: Int): Task? {
        return try {
            val response = api.getTaskDetail(id)
            if (response.isSuccess) response.data else null
        } catch (e: Exception) {
            Log.e("TaskRepository", "getTaskDetail failed", e)
            null
        }
    }

    suspend fun deleteTask(id: Int): Boolean {
        return try {
            api.deleteTask(id).isSuccessful
        } catch (e: Exception) {
            Log.e("TaskRepository", "deleteTask failed", e)
            false
        }
    }
}