package com.example.viikko4.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import com.example.viikko4.viewModel.TaskViewModel
import androidx.compose.material3.Card
import androidx.compose.foundation.lazy.items
import com.example.viikko4.model.Task
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun HomeScreen(taskViewModel: TaskViewModel,
               onNavigateCalendar: () -> Unit) {

    val tasks by taskViewModel.tasks.collectAsState()
    var selectedTask by remember { mutableStateOf<Task?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    if (showAddDialog) {
        AddDialog(
            onDismiss = { showAddDialog = false },
            onSave = { title, description, dueDate ->
                taskViewModel.addTask(title, description, dueDate)
            }
        )
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Tasks",
                actionIcon = Icons.Default.DateRange,
                onActionClick = onNavigateCalendar
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Spacer(modifier = Modifier.height(height = 4.dp))

                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(tasks) { task ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            onClick = { selectedTask = task }
                        ) {
                            TaskRow(
                                task = task,
                                onToggle = { taskViewModel.toggleDone(task.id) },
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(height = 16.dp))


                Button(
                    onClick = { showAddDialog = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Add Task")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(onClick = {
                        taskViewModel.filterByDone(true)
                    }) {
                        Text("Show done")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(onClick = {
                        taskViewModel.reset()
                    }) {
                        Text("Reset")
                    }
                }

                selectedTask?.let {
                    TaskDetailDialog(
                        task = it,
                        onClose = { selectedTask = null },
                        onUpdate = { updated ->
                            taskViewModel.updateTask(updated)
                            selectedTask = null
                        },
                        onDelete = {
                            taskViewModel.removeTask(it.id)
                            selectedTask = null
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun TaskRow(
    task: Task,
    onToggle: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = task.done,
                onCheckedChange = { onToggle() }
            )
            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(text = task.title)

                if (task.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = task.description,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}