package com.example.chattask.ui.screens.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.chattask.ui.base.BaseScreen

@Composable
fun SettingsScreen(navController: NavController) {
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    BaseScreen(navController = navController, viewModel = settingsViewModel) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Settings Screen")
        }
    }
}