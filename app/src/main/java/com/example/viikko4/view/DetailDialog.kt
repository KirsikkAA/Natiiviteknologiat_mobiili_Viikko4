package com.example.viikko4.view

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.viikko4.model.Task
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*


@Composable
fun TaskDetailDialog(
    task: Task,
    onClose: () -> Unit,
    onUpdate: (Task) -> Unit,
    onDelete: () -> Unit
) {
    var title by remember { mutableStateOf(task.title) }
    var description by remember { mutableStateOf(task.description) }

    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("Edit task") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                onUpdate(task.copy(
                    title = title,
                    description = description))
            }) {
                Text("Save")
            }
        },
        dismissButton = {
            Row {
                Button(
                    onClick = onDelete,
                    colors = ButtonDefaults.buttonColors(
                    )
                ) {
                    Text("Delete")
                }
                Spacer(modifier = Modifier.width(3.dp))

                Button(onClick = onClose) {
                    Text("Cancel")
                }
            }
        }
    )
}