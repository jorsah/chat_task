package com.example.chattask.domain.models

import androidx.compose.ui.graphics.vector.ImageVector

data class ChatItem(
    val id: String,
    val icon: ImageVector,
    val name: String,
    val lastMessage: String,
    val lastMessageTime: String
)