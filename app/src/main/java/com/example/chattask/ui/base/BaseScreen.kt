package com.example.chattask.ui.base

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@Composable
fun <T : BaseViewModel> BaseScreen(
    navController: NavController,
    viewModel: T,
    content: @Composable () -> Unit
) {
    LaunchedEffect(key1 = Unit) {
        viewModel.navigation.onEach {
            it.invoke(navController)
        }.launchIn(this)
    }
    content()
}