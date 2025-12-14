package com.example.chattask.domain.use_case

import com.example.chattask.domain.repository.ChatRepository
import javax.inject.Inject

class EditMessageUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chatId: String, messageId: String, newContent: String) {
        repository.editMessage(chatId, messageId, newContent)
    }
}