package com.example.chattask.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.chattask.ui.screens.chats.chat.ChatScreen
import com.example.chattask.ui.screens.chats.list.ChatsScreen
import com.example.chattask.ui.screens.history.HistoryScreen
import com.example.chattask.ui.screens.home.HomeScreen
import com.example.chattask.ui.screens.settings.SettingsScreen

data class ScreenDestination(
    val route: String,
    val isFullScreen: Boolean = false,
    val showGenericTopBar: Boolean = true,
    val content: @Composable (NavController) -> Unit
)

val appScreens = listOf(
    ScreenDestination(
        route = BottomNavItem.Home.route,
        content = { navController -> HomeScreen(navController) }
    ),
    ScreenDestination(
        route = BottomNavItem.Chats.route,
        showGenericTopBar = false,
        content = { navController -> ChatsScreen(navController) }
    ),
    ScreenDestination(
        route = BottomNavItem.History.route,
        content = { navController -> HistoryScreen(navController) }
    ),
    ScreenDestination(
        route = BottomNavItem.Settings.route,
        content = { navController -> SettingsScreen(navController) }
    ),
    ScreenDestination(
        route = "chat/{chatId}",
        isFullScreen = true,
        showGenericTopBar = false,
        content = { navController -> ChatScreen(navController) }
    )
)