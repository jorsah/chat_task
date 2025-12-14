package com.example.chattask.domain.use_case

import com.example.chattask.domain.models.Chat
import com.example.chattask.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChatsUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    operator fun invoke(): Flow<List<Chat>> {
        return repository.getChats()
    }
}