package com.example.chattask.ui.screens.chats.chat

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.chattask.domain.models.Chat
import com.example.chattask.domain.models.Message
import com.example.chattask.domain.models.MessageType
import com.example.chattask.domain.use_case.AddMessageUseCase
import com.example.chattask.domain.use_case.AddReactionUseCase
import com.example.chattask.domain.use_case.DeleteMessageUseCase
import com.example.chattask.domain.use_case.EditMessageUseCase
import com.example.chattask.domain.use_case.GetChatUseCase
import com.example.chattask.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getChatUseCase: GetChatUseCase,
    private val addMessageUseCase: AddMessageUseCase,
    private val addReactionUseCase: AddReactionUseCase,
    private val editMessageUseCase: EditMessageUseCase,
    private val deleteMessageUseCase: DeleteMessageUseCase
) : BaseViewModel() {
    private val chatId: String = savedStateHandle["chatId"]!!
    private val _chat = MutableStateFlow<Chat?>(null)
    val chat = _chat.asStateFlow()

    init {
        getChatUseCase(chatId).onEach {
            _chat.value = it
        }.launchIn(viewModelScope)
    }

    fun sendMessage(text: String) {
        viewModelScope.launch {
            val message = Message(
                content = text,
                timestamp = "Now",
                messageType = MessageType.TEXT,
                isMyMessage = true
            )
            addMessageUseCase(chatId, message)
        }
    }

    fun sendImages(imageUris: List<String>) {
        viewModelScope.launch {
            imageUris.forEach {
                val message = Message(
                    content = it,
                    timestamp = "Now",
                    messageType = MessageType.IMAGE,
                    isMyMessage = true
                )
                addMessageUseCase(chatId, message)
            }
        }
    }

    fun sendFile(uri: Uri, fileName: String) {
        viewModelScope.launch {
            val message = Message(
                content = uri.toString(),
                timestamp = "Now",
                messageType = MessageType.FILE,
                isMyMessage = true,
                fileName = fileName
            )
            addMessageUseCase(chatId, message)
        }
    }

    fun addReaction(messageId: String, reaction: String) {
        viewModelScope.launch {
            addReactionUseCase(chatId, messageId, reaction)
        }
    }

    fun editMessage(messageId: String, newContent: String) {
        viewModelScope.launch {
            editMessageUseCase(chatId, messageId, newContent)
        }
    }

    fun deleteMessage(messageId: String) {
        viewModelScope.launch {
            deleteMessageUseCase(chatId, messageId)
        }
    }
}