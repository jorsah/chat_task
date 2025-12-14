package com.example.chattask.domain.use_case

import com.example.chattask.domain.repository.ChatRepository
import javax.inject.Inject

class AddReactionUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chatId: String, messageId: String, reaction: String) {
        repository.addReaction(chatId, messageId, reaction)
    }
}