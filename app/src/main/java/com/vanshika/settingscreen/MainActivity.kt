package com.vanshika.settingscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.vanshika.settingscreen.ui.theme.SettingScreenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SettingScreenTheme {
                Setting()
            }
        }
    }
}

@Composable
fun Setting(){
    var isDarkTheme by remember { mutableStateOf(false) }
    SettingScreen(
        darkModeEnabled = isDarkTheme,
        onDarkModeChanged = {isDarkTheme = it}
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SettingScreenTheme {
        Setting()
    }
}