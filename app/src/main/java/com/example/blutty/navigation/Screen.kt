package com.example.blutty.navigation

sealed class Screen(val label: String)

data object Home: Screen("Home")
data object Settings: Screen("Settings")
data object About: Screen("About")
