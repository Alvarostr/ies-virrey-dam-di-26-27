package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var notifications by rememberSaveable { mutableStateOf(true) }
    var theme by rememberSaveable { mutableStateOf("Auto") }
    var volume by rememberSaveable { mutableStateOf(5f) }
    var showReset by rememberSaveable { mutableStateOf(false) }

    SettingsContent(
        notifications = notifications,
        theme = theme,
        volume = volume,
        onNotificationsChange = { notifications = it },
        onThemeChange = { theme = it },
        onVolumeChange = { volume = it },
        onResetClick = { showReset = true },
        modifier = modifier
    )

    if (showReset) {
        ConfirmDialog(
            title = "Reset settings",
            message = "All the settings will go back to their default values.",
            onConfirm = {
                notifications = true
                theme = "Auto"
                volume = 5f
                showReset = false
            },
            onDismiss = { showReset = false }
        )
    }
}
@Composable
fun SettingsContent(
    notifications: Boolean,
    theme: String,
    volume: Float,
    onNotificationsChange: (Boolean) -> Unit,
    onThemeChange: (String) -> Unit,
    onVolumeChange: (Float) -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Settings", style = MaterialTheme.typography.headlineMedium)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Notifications")
                Switch(checked = notifications, onCheckedChange = onNotificationsChange)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Theme", fontWeight = FontWeight.Bold)
            RadioGroup(listOf("Light", "Dark", "Auto"), theme, onSelect = onThemeChange)

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Volume: ${volume.roundToInt()}", fontWeight = FontWeight.Bold)
            Slider(
                value = volume,
                onValueChange = onVolumeChange,
                valueRange = 0f..10f,
                steps = 9
            )

            Button(onClick = onResetClick, modifier = Modifier.fillMaxWidth()) {
                Text("Reset")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SettingsContentPreview() {
        SettingsContent(
            notifications = true, theme = "Dark", volume = 7f,
            onNotificationsChange = { }, onThemeChange = { },
            onVolumeChange = { }, onResetClick = { }
        )
    }



