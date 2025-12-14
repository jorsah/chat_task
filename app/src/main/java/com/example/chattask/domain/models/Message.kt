package com.example.chattask.domain.models

import java.util.UUID

data class Message(
    val id: String = UUID.randomUUID().toString(),
    val content: String,
    val timestamp: String,
    val messageType: MessageType,
    val isMyMessage: Boolean,
    val fileName: String? = null,
    val reactions: List<String>? = emptyList(),
    val isEdited: Boolean = false
)