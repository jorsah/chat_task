package com.example.chattask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.chattask.ui.base.BaseScreen
import com.example.chattask.ui.navigation.AppNavigation
import com.example.chattask.ui.navigation.BottomNavItem
import com.example.chattask.ui.navigation.appScreens
import com.example.chattask.ui.theme.ChatTaskTheme
import com.example.chattask.ui.theme.Dimens
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChatTaskTheme {
                val navController = rememberNavController()
                BaseScreen(navController = navController, viewModel = mainViewModel) {
                    MainScreen(navController, mainViewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainScreen(navController: NavHostController, mainViewModel: MainViewModel) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val currentScreenConfig = appScreens.find { it.route == currentRoute }

    val isFullScreen = currentScreenConfig?.isFullScreen ?: false
    val showGenericTopBar = currentScreenConfig?.showGenericTopBar ?: true

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Chats,
        BottomNavItem.History,
        BottomNavItem.Settings
    )
    val currentScreenName = items.find { it.route == currentRoute }?.label ?: ""

    Scaffold(
        topBar = {
            if (!isFullScreen && showGenericTopBar) {
                TopAppBar(
                    title = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = currentScreenName)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White,
                        titleContentColor = Color(0xFF007AFF)
                    )
                )
            }
        },
        bottomBar = {
            if (!isFullScreen) {
                BottomTabBar(navController, mainViewModel)
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            AppNavigation(navController)
        }
    }
}

@Composable
fun BottomTabBar(navController: NavController, mainViewModel: MainViewModel) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Chats,
        BottomNavItem.History,
        BottomNavItem.Settings
    )
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    TabRow(
        selectedTabIndex = items.indexOfFirst { it.route == currentRoute }.coerceAtLeast(0),
        containerColor = Color.White,
        contentColor = Color(0xFF999999),
        modifier = Modifier.padding(bottom = Dimens.Padding.medium)
    ) {
        items.forEach { item ->
            Tab(
                icon = { Icon(item.icon, contentDescription = item.label) },
                text = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = { mainViewModel.onNavigate(item) },
                selectedContentColor = Color(0xFF007AFF),
                unselectedContentColor = Color(0xFF999999)
            )
        }
    }
}