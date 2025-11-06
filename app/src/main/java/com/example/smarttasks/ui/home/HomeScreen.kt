package com.example.smarttasks.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.smarttasks.ui.components.EmptyView
import com.example.smarttasks.ui.components.TaskCard
import com.example.smarttasks.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: TaskViewModel = viewModel()) {
    val tasks by viewModel.tasks.collectAsState()

    // SỬA LỖI: Lấy thêm state isLoading và errorMessage
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    // SỬA LỖI: Chủ động gọi API khi HomeScreen được hiển thị
    LaunchedEffect(Unit) {
        viewModel.getAllTasks()
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("SmartTasks") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* thêm task mới sau */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize() // Sửa lỗi: fillMaxSize cho Box
                .padding(padding),
            contentAlignment = Alignment.Center // Căn giữa cho spinner/empty
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator()
                }
                // Hiển thị lỗi HOẶC danh sách rỗng
                errorMessage != null -> {
                    EmptyView(message = errorMessage!!)
                }
                tasks.isEmpty() -> {
                    // Trường hợp này đã được xử lý bởi errorMessage "No Tasks Yet!"
                    // nhưng để đây cho chắc chắn
                    EmptyView()
                }
                else -> {
                    // Chỉ hiển thị LazyColumn khi có dữ liệu
                    LazyColumn(modifier = Modifier.fillMaxSize()) { // fillMaxSize
                        items(tasks) { task ->
                            TaskCard(task) {
                                navController.navigate("detail/${task.id}")
                            }
                        }
                    }
                }
            }
        }
    }
}