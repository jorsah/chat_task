package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chattask.domain.models.Chat
import com.example.chattask.domain.models.Message
import com.example.chattask.ui.theme.Dimens

@Composable
fun MessageList(
    chat: Chat,
    innerPadding: PaddingValues,
    onLongPress: (message: Message, y: Int, height: Int) -> Unit
) {
    val messages = remember(chat.messages) { chat.messages.reversed() }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = Dimens.Padding.small)
            .padding(bottom = Dimens.Padding.large),
        reverseLayout = true
    ) {
        itemsIndexed(messages) { index, message ->
            val isLastInGroup = if (index == 0) {
                true
            } else {
                val nextMessage = messages.getOrNull(index - 1)
                nextMessage?.isMyMessage != message.isMyMessage
            }

            MessageBubble(
                message = message,
                showTail = isLastInGroup,
                onLongPress = { msg, yPos, height ->
                    onLongPress(msg, yPos, height)
                }
            )

            val space = if (isLastInGroup) Dimens.Padding.medium else 2.dp
            Spacer(modifier = Modifier.height(space))
        }
    }
}