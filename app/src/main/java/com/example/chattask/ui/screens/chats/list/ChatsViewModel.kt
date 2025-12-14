package com.example.chattask.ui.screens.chats.list

import androidx.lifecycle.viewModelScope
import com.example.chattask.domain.use_case.GetChatsUseCase
import com.example.chattask.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ChatsViewModel @Inject constructor(
     getChatsUseCase: GetChatsUseCase
) : BaseViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val chats = searchQuery.combine(getChatsUseCase()) { query, chats ->
        if (query.isBlank()) {
            chats
        } else {
            chats.filter { it.name.contains(query, ignoreCase = true) }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onChatItemClick(chatId: String) {
        openDestination {
            it.navigate("chat/$chatId")
        }
    }
}