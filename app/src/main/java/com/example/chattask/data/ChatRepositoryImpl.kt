package com.example.chattask.data

import android.content.Context
import com.example.chattask.domain.models.Chat
import com.example.chattask.domain.models.Message
import com.example.chattask.domain.repository.ChatRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val context: Context
) : ChatRepository {

    private val _chats = MutableStateFlow<List<Chat>>(emptyList())

    init {
        _chats.value = loadChatsFromAssets()
    }

    private fun loadChatsFromAssets(): List<Chat> {
        val jsonString: String
        try {
            jsonString = context.assets.open("chats.json").bufferedReader().use { it.readText() }
        } catch (ioException: IOException) {
            ioException.printStackTrace()
            return emptyList()
        }
        val listType = object : TypeToken<List<Chat>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }

    override fun getChats(): Flow<List<Chat>> {
        return _chats.asStateFlow()
    }

    override fun getChat(chatId: String): Flow<Chat?> {
        return getChats().map { chats -> chats.find { it.id == chatId } }
    }

    override suspend fun addMessage(chatId: String, message: Message) {
        val currentChats = _chats.value.toMutableList()
        val chatIndex = currentChats.indexOfFirst { it.id == chatId }
        if (chatIndex != -1) {
            val chat = currentChats[chatIndex]
            val updatedMessages = chat.messages.toMutableList().apply { add(message) }
            currentChats[chatIndex] = chat.copy(messages = updatedMessages)
            _chats.value = currentChats
        }
    }

    override suspend fun addReaction(chatId: String, messageId: String, reaction: String) {
        val currentChats = _chats.value.toMutableList()
        val chatIndex = currentChats.indexOfFirst { it.id == chatId }
        if (chatIndex != -1) {
            val chat = currentChats[chatIndex]
            val messageIndex = chat.messages.indexOfFirst { it.id == messageId }
            if (messageIndex != -1) {
                val message = chat.messages[messageIndex]
                val updatedReactions = message.reactions.orEmpty().toMutableList().apply { add(reaction) }
                val updatedMessage = message.copy(reactions = updatedReactions)
                val updatedMessages = chat.messages.toMutableList().apply { this[messageIndex] = updatedMessage }
                currentChats[chatIndex] = chat.copy(messages = updatedMessages)
                _chats.value = currentChats
            }
        }
    }

    override suspend fun editMessage(chatId: String, messageId: String, newContent: String) {
        val currentChats = _chats.value.toMutableList()
        val chatIndex = currentChats.indexOfFirst { it.id == chatId }
        if (chatIndex != -1) {
            val chat = currentChats[chatIndex]
            val messageIndex = chat.messages.indexOfFirst { it.id == messageId }
            if (messageIndex != -1) {
                val message = chat.messages[messageIndex]
                val updatedMessage = message.copy(content = newContent, isEdited = true)
                val updatedMessages = chat.messages.toMutableList().apply { this[messageIndex] = updatedMessage }
                currentChats[chatIndex] = chat.copy(messages = updatedMessages)
                _chats.value = currentChats
            }
        }
    }

    override suspend fun deleteMessage(chatId: String, messageId: String) {
        val currentChats = _chats.value.toMutableList()
        val chatIndex = currentChats.indexOfFirst { it.id == chatId }
        if (chatIndex != -1) {
            val chat = currentChats[chatIndex]
            val updatedMessages = chat.messages.filter { it.id != messageId }
            currentChats[chatIndex] = chat.copy(messages = updatedMessages)
            _chats.value = currentChats
        }
    }
}