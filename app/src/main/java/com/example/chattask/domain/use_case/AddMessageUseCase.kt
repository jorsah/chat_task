package com.example.chattask.domain.use_case

import com.example.chattask.domain.models.Message
import com.example.chattask.domain.repository.ChatRepository
import javax.inject.Inject

class AddMessageUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chatId: String, message: Message) {
        repository.addMessage(chatId, message)
    }
}