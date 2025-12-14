package com.example.chattask.domain.models

import androidx.compose.ui.graphics.vector.ImageVector

data class Chat(
    val id: String,
    val name: String,
    val icon: ImageVector?,
    val messages: List<Message>
)
