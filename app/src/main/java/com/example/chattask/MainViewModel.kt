package com.example.chattask

import com.example.chattask.ui.base.BaseViewModel
import com.example.chattask.ui.navigation.BottomNavItem
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : BaseViewModel() {

    fun onNavigate(item: BottomNavItem) {
        openDestination {
            it.navigate(item.route) {
                it.graph.startDestinationRoute?.let { popUpTo(it) { saveState = true } }
                launchSingleTop = true
                restoreState = true
            }
        }
    }
}