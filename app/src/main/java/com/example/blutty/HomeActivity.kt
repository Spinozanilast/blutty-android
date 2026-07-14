package com.example.blutty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.blutty.navigation.About
import com.example.blutty.navigation.Home
import com.example.blutty.navigation.Screen
import com.example.blutty.navigation.Settings
import com.example.blutty.ui.screens.AboutScreen
import com.example.blutty.ui.screens.HomeScreen
import com.example.blutty.ui.screens.SettingsScreen
import com.example.blutty.ui.theme.BluttyTheme

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BluttyTheme(dynamicColor = false) {
                MainScreen()
            }
        }
    }
}

data class BottomNavItem(
    val destination: Screen,
    val iconResId: Int
)

private val bottomNavItems = listOf(
    BottomNavItem(Home,  R.drawable.home_24px),
    BottomNavItem(Settings,  R.drawable.settings_24px),
    BottomNavItem(About,  R.drawable.info_24px),
)

@Composable
fun MainScreen() {
    val backStack = remember { mutableStateListOf<Screen>(Home) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        selected = backStack.lastOrNull() == item.destination,
                        onClick = {
                            backStack.clear()
                            backStack.add(item.destination)
                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = item.iconResId),
                                contentDescription = item.destination.label
                            )
                        },
                        label = { Text(item.destination.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryProvider = { key ->
                when (key) {
                    is Home -> NavEntry(key) { HomeScreen() }
                    is Settings -> NavEntry(key) { SettingsScreen() }
                    is About -> NavEntry(key) { AboutScreen() }
                    else -> NavEntry(key) { Text("Unknown") }
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}
