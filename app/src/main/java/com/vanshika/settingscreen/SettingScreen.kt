package com.vanshika.settingscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingScreen(
    darkModeEnabled: Boolean,
    onDarkModeChanged: (Boolean) -> Unit
) {
    var notificationEnabled by remember { mutableStateOf(true) }
    var autoUpdateEnabled by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Setting") },
                colors = TopAppBarDefaults.mediumTopAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "Preferences",
                style = MaterialTheme.typography.titleMedium
            )

            Divider(
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "Dark Mode",
                    modifier = Modifier.weight(1f)
                )

                Switch(
                    checked = darkModeEnabled,
                    onCheckedChange = onDarkModeChanged
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "Notification",
                    modifier = Modifier.weight(1f)
                )

                Switch(
                    checked = notificationEnabled,
                    onCheckedChange = {notificationEnabled = it}
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "Auto-Update",
                    modifier = Modifier.weight(1f)
                )
                Checkbox(
                    checked = autoUpdateEnabled,
                    onCheckedChange = {autoUpdateEnabled = it}
                )
            }

            Divider(
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Text(
                text = "Dark mode is $darkModeEnabled." +
                        "Notifications are ${if(notificationEnabled) "on" else "off"}." +
                        "Auto-Update is ${if (autoUpdateEnabled) "enabled" else "disabled"}".trimIndent(),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}