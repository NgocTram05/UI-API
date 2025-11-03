package com.example.smarttasks.data.remote

import com.example.smarttasks.data.model.TaskDetailResponse
import com.example.smarttasks.data.model.TasksResponse
import retrofit2.Response
import retrofit2.http.*

interface TaskApiService {
    @GET("researchUTH/tasks")
    suspend fun getAllTasks(): TasksResponse

    @GET("researchUTH/task/{id}")
    suspend fun getTaskDetail(@Path("id") id: Int): TaskDetailResponse

    @DELETE("researchUTH/task/{id}")
    suspend fun deleteTask(@Path("id") id: Int): Response<Unit>
}