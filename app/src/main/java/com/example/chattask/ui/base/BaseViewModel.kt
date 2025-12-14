package com.example.chattask.ui.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel : ViewModel() {

    private val _navigation = MutableSharedFlow<(NavController) -> Unit>()
    val navigation = _navigation.asSharedFlow()

    fun openDestination(navAction: (NavController) -> Unit) {
        viewModelScope.launch {
            _navigation.emit(navAction)
        }
    }

    fun backButton() {
        openDestination {
            it.popBackStack()
        }
    }
}