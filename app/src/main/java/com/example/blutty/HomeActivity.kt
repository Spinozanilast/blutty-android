package com.example.blutty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
    val iconResId: Int,
    val labelResId: Int
)

private val bottomNavItems = listOf(
    BottomNavItem(Home, R.drawable.house_icon, R.string.nav_home),
    BottomNavItem(Settings, R.drawable.gear_icon, R.string.nav_settings),
    BottomNavItem(About, R.drawable.info_icon, R.string.nav_about),
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MainScreen() {
    val backStack = remember { mutableStateListOf<Screen>(Home) }
    var currentScreen: Screen by remember { mutableStateOf(Home) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        selected = currentScreen == item.destination,
                        onClick = {
                            currentScreen = item.destination
                            backStack.clear()
                            backStack.add(item.destination)
                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = item.iconResId),
                                contentDescription = stringResource(item.labelResId),
                            )
                        },
                        label = { Text(stringResource(item.labelResId)) },
                    )
                }

            }
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(screenTitleResId(currentScreen)),
                        style = MaterialTheme.typography.headlineLarge,
                    )
                },
            )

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

private fun screenTitleResId(screen: Screen): Int = when (screen) {
    is Home -> R.string.nav_home
    is Settings -> R.string.nav_settings
    is About -> R.string.about_app
}
