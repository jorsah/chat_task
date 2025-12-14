package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.IntOffset
import com.example.chattask.domain.models.MessageType
import com.example.chattask.ui.screens.chats.chat.model.SelectedMessageData
import com.example.chattask.ui.theme.Dimens
import com.example.chattask.ui.theme.OverlayFogColor
import com.example.chattask.ui.theme.ReceiverBubbleColor
import com.example.chattask.ui.theme.SenderBubbleColor

@Composable
fun MessageSelectionOverlay(
    selectedMessageData: SelectedMessageData,
    onDismiss: () -> Unit,
    onReply: () -> Unit,
    onCopy: (String) -> Unit,
    onForward: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onSelect: () -> Unit,
    onReact: (String) -> Unit
) {
    val selectedMessage = selectedMessageData.message
    val density = LocalDensity.current
    val screenHeight = LocalWindowInfo.current.containerSize.height

    val reactionHeightPx = with(density) { Dimens.ComponentSize.reactionHeight.toPx() }
    val menuItemHeightPx = with(density) { Dimens.ComponentSize.menuItemHeight.toPx() }
    var estimatedMenuHeightPx = menuItemHeightPx * 3
    if (selectedMessage.messageType == MessageType.TEXT) estimatedMenuHeightPx += menuItemHeightPx

    if (selectedMessage.isMyMessage) {
        if (selectedMessage.messageType == MessageType.TEXT) estimatedMenuHeightPx += menuItemHeightPx
        estimatedMenuHeightPx += menuItemHeightPx
    }

    val messageBottomY = selectedMessageData.yPosition + selectedMessageData.height
    val spaceBelow = screenHeight - messageBottomY

    val showMenuAbove = spaceBelow < (estimatedMenuHeightPx + with(density) { Dimens.ComponentSize.menuSpacing2.toPx() })

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(OverlayFogColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { onDismiss() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset(0, selectedMessageData.yPosition) }
                .padding(horizontal = Dimens.Padding.large),
            contentAlignment = if (selectedMessage.isMyMessage) Alignment.CenterEnd else Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(Dimens.ComponentSize.bubbleCornerRadius))
                    .background(if (selectedMessage.isMyMessage) SenderBubbleColor else ReceiverBubbleColor)
            ) {
                BubbleContent(message = selectedMessage)
            }
        }

        val reactionOffsetY = selectedMessageData.yPosition - reactionHeightPx.toInt()
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset(0, reactionOffsetY.coerceAtLeast(0)) }
                .padding(horizontal = Dimens.Padding.extraLarge),
            contentAlignment = if (selectedMessage.isMyMessage) Alignment.CenterEnd else Alignment.CenterStart
        ) {
            ReactionsRow(onReact = onReact)
        }

        val menuOffsetY = if (showMenuAbove) {
            reactionOffsetY - estimatedMenuHeightPx.toInt() - with(density) { Dimens.ComponentSize.menuSpacing.toPx() }.toInt()
        } else {
            selectedMessageData.yPosition + selectedMessageData.height + with(density) { Dimens.ComponentSize.menuSpacing.toPx() }.toInt()
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset(0, menuOffsetY) }
                .padding(horizontal = Dimens.Padding.extraLarge),
            contentAlignment = if (selectedMessage.isMyMessage) Alignment.CenterEnd else Alignment.CenterStart
        ) {
            ActionList(
                isMyMessage = selectedMessage.isMyMessage,
                messageType = selectedMessage.messageType,
                onReply = onReply,
                onCopy = { onCopy(selectedMessage.content) },
                onForward = onForward,
                onEdit = onEdit,
                onDelete = onDelete,
                onSelect = onSelect
            )
        }
    }
}