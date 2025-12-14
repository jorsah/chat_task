package com.example.chattask.ui.screens.chats.chat.model

import com.example.chattask.domain.models.Message

data class SelectedMessageData(
    val message: Message,
    val yPosition: Int,
    val height: Int
)
