package com.example.viikko4.view

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    actionIcon: ImageVector,
    onActionClick: () -> Unit
) {
    TopAppBar(
        title = {Text(title)},
        actions = {
            IconButton(onClick = onActionClick){
                Icon(actionIcon, contentDescription = null)
            }
        }
    )
}