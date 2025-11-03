package com.example.smarttasks.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

    Scaffold(
        topBar = { TopAppBar(title = { Text("SmartTasks") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* thêm task mới sau */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            if (tasks.isEmpty()) {
                EmptyView()
            } else {
                LazyColumn {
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


