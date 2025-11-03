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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(taskId: Int, navController: NavController, viewModel: TaskViewModel = viewModel()) {
    val task by viewModel.selectedTask.collectAsState()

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
        task?.let { taskDetail ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp)
            ) {
                // 1. Tiêu đề và Mô tả
                item {
                    Text(
                        taskDetail.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        taskDetail.description ?: "No description",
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
                        InfoChip("Category", taskDetail.category ?: "N/A")
                        InfoChip("Status", taskDetail.status)
                        InfoChip("Priority", taskDetail.priority ?: "N/A")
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
                items(taskDetail.subtasks) { subtask ->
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
                items(taskDetail.attachments) { attachment ->
                    AttachmentItem(attachment)
                }

                item {
                    Spacer(Modifier.height(32.dp)) // Thêm khoảng trống ở dưới
                }
            }
        } ?: Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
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