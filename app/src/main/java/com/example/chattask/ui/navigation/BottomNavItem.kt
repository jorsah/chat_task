package com.example.chattask.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Home : BottomNavItem("home", Icons.Outlined.Home, "Home")
    object Chats : BottomNavItem("chats", Icons.Outlined.MailOutline, "Chats")
    object History : BottomNavItem("history", Icons.Outlined.List, "History")
    object Settings : BottomNavItem("settings", Icons.Outlined.Settings, "Settings")
}
