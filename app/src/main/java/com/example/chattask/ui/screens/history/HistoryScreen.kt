package com.example.chattask.ui.screens.history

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
fun HistoryScreen(navController: NavController) {
    val historyViewModel: HistoryViewModel = hiltViewModel()
    BaseScreen(navController = navController, viewModel = historyViewModel) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "History Screen")
        }
    }
}