package com.example.smarttasks.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Attachment
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.smarttasks.data.model.Attachment
import com.example.smarttasks.data.model.Subtask
import com.example.smarttasks.viewmodel.TaskViewModel
// Thêm import này để dùng lại EmptyView cho thông báo lỗi
import com.example.smarttasks.ui.components.EmptyView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(taskId: Int, navController: NavController, viewModel: TaskViewModel = viewModel()) {

    // SỬA LỖI: Lấy tất cả các state cần thiết
    val task by viewModel.selectedTask.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    // Đặt lại task về null khi thoát màn hình
    DisposableEffect(Unit) {
        onDispose {
            viewModel.clearSelectedTask() // Cần thêm hàm này vào ViewModel
        }
    }

    LaunchedEffect(taskId) {
        viewModel.getTaskById(taskId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.deleteTask(taskId)
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            )
        }
    ) { padding ->
        // SỬA LỖI: Dùng Box và when để xử lý 3 trạng thái
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when {
                // 1. Trạng thái Đang Tải
                isLoading -> {
                    CircularProgressIndicator()
                }

                // 2. Trạng thái Lỗi
                errorMessage != null -> {
                    EmptyView(message = errorMessage ?: "Đã xảy ra lỗi")
                }

                // 3. Trạng thái Thành Công
                task != null -> {
                    // Đặt LazyColumn của bạn vào đây
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp)
                    ) {
                        // 1. Tiêu đề và Mô tả
                        item {
                            Text(
                                task!!.title, // An toàn vì task không null
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 16.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                task!!.description ?: "No description",
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Spacer(Modifier.height(16.dp))
                        }

                        // 2. Hàng thông tin (Category, Status, Priority)
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround,
                                verticalAlignment = Alignment.Top
                            ) {
                                InfoChip("Category", task!!.category ?: "N/A")
                                InfoChip("Status", task!!.status)
                                InfoChip("Priority", task!!.priority ?: "N/A")
                            }
                            Spacer(Modifier.height(16.dp))
                            Divider()
                        }

                        // 3. Subtasks
                        item {
                            Text(
                                "Subtasks",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 16.dp)
                            )
                        }
                        items(task!!.subtasks) { subtask ->
                            SubtaskItem(subtask)
                        }

                        // 4. Attachments
                        item {
                            Spacer(Modifier.height(16.dp))
                            Text(
                                "Attachments",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 16.dp)
                            )
                        }
                        items(task!!.attachments) { attachment ->
                            AttachmentItem(attachment)
                        }

                        item {
                            Spacer(Modifier.height(32.dp)) // Thêm khoảng trống ở dưới
                        }
                    }
                }
                // (Trường hợp else: trạng thái ban đầu, cũng sẽ bị isLoading bắt
                // nên không cần xử lý)
            }
        }
    }
}

// Composable phụ cho các ô thông tin
@Composable
private fun InfoChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        Spacer(Modifier.height(4.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Text(
                value,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Composable phụ cho Subtask
@Composable
private fun SubtaskItem(subtask: Subtask) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = subtask.isCompleted,
            onCheckedChange = { /* Thường thì sẽ gọi ViewModel ở đây */ }
        )
        Spacer(Modifier.width(8.dp))
        Text(subtask.title, style = MaterialTheme.typography.bodyLarge)
    }
}

// Composable phụ cho Attachment
@Composable
private fun AttachmentItem(attachment: Attachment) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Attachment, contentDescription = "Attachment")
            Spacer(Modifier.width(12.dp))
            Text(attachment.fileName, style = MaterialTheme.typography.bodyMedium)
        }
    }
}