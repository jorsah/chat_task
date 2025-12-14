package com.example.chattask.domain.repository

import com.example.chattask.domain.models.Chat
import com.example.chattask.domain.models.Message
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getChats(): Flow<List<Chat>>
    fun getChat(chatId: String): Flow<Chat?>
    suspend fun addMessage(chatId: String, message: Message)
    suspend fun addReaction(chatId: String, messageId: String, reaction: String)
    suspend fun editMessage(chatId: String, messageId: String, newContent: String)
    suspend fun deleteMessage(chatId: String, messageId: String)
}