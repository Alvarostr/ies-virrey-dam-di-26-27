package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Exercise47(modifier: Modifier = Modifier) {
    var pending by rememberSaveable { mutableStateOf<String?>(null) }
    var lastDeleted by rememberSaveable { mutableStateOf<String?>(null) }

    Exercise47Content(
        items = listOf("Milk", "Bread", "Eggs"),
        lastDeleted = lastDeleted,
        onDeleteClick = { pending = it },
        modifier = modifier
    )

    pending?.let { item ->
        ConfirmDialog(
            title = "Delete item",
            message = "Delete $item?",
            onConfirm = { lastDeleted = item; pending = null },
            onDismiss = { pending = null }
        )
    }
}
@Composable
fun Exercise47Content(
    items: List<String>,
    lastDeleted: String?,
    onDeleteClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        items.forEach { item ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(item, modifier = Modifier.weight(1f))
                TextButton(onClick = { onDeleteClick(item) }) { Text("Delete") }
            }
        }
        lastDeleted?.let { Text("Deleted: $it") }
    }
}

@Composable
@Preview
fun MyPreviewExercise47(){
    Exercise47Content(listOf("Milk", "Bread", "Eggs"), lastDeleted = "Bread", onDeleteClick = { })
}