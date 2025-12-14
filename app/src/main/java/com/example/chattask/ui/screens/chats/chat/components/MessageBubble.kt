package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chattask.domain.models.Message
import com.example.chattask.ui.theme.ReceiverBubbleColor
import com.example.chattask.ui.theme.SenderBubbleColor

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MessageBubble(
    message: Message,
    showTail: Boolean,
    onLongPress: (message: Message, yPos: Int, height: Int) -> Unit
) {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp

    var bubbleY by remember { mutableIntStateOf(0) }
    var bubbleHeight by remember { mutableIntStateOf(0) }

    val bubbleColor = if (message.isMyMessage) SenderBubbleColor else ReceiverBubbleColor

    val tailSize = 8.dp

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .onGloballyPositioned { coordinates ->
                bubbleY = coordinates.positionInRoot().y.toInt()
                bubbleHeight = coordinates.size.height
            }
            .combinedClickable(
                onClick = { },
                onLongClick = { onLongPress(message, bubbleY, bubbleHeight) }
            ),
        contentAlignment = if (message.isMyMessage) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            if (!message.isMyMessage) {
                if (showTail) {
                    MessageTail(color = bubbleColor, isMyMessage = false, size = tailSize)
                } else {
                    Spacer(modifier = Modifier.width(tailSize))
                }
            }

            Column(horizontalAlignment = if (message.isMyMessage) Alignment.End else Alignment.Start) {
                Box(
                    modifier = Modifier
                        .widthIn(max = screenWidth * 0.75f)
                        .clip(
                            RoundedCornerShape(
                                topStart = 18.dp,
                                topEnd = 18.dp,
                                bottomStart = if (!message.isMyMessage && showTail) 0.dp else 18.dp,
                                bottomEnd = if (message.isMyMessage && showTail) 0.dp else 18.dp
                            )
                        )
                        .background(bubbleColor)
                ) {
                    BubbleContent(message)
                }

                if (message.reactions.orEmpty().isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .offset(y = (-10).dp)
                            .background(Color.White, CircleShape)
                            .border(1.dp, Color(0xFFE5E5EA), CircleShape)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        message.reactions.orEmpty().distinct() // Safely access reactions
                            .forEach { reaction -> Text(reaction, fontSize = 12.sp) }
                    }
                }
            }

            if (message.isMyMessage) {
                if (showTail) {
                    MessageTail(color = bubbleColor, isMyMessage = true, size = tailSize)
                } else {
                    Spacer(modifier = Modifier.width(tailSize))
                }
            }
        }
    }
}

@Composable
fun MessageTail(color: Color, isMyMessage: Boolean, size: androidx.compose.ui.unit.Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val path = Path()
        if (isMyMessage) {
            path.moveTo(0f, 0f)
            path.lineTo(this.size.width, this.size.height)
            path.lineTo(0f, this.size.height)
            path.close()
        } else {
            path.moveTo(this.size.width, 0f)
            path.lineTo(0f, this.size.height)
            path.lineTo(this.size.width, this.size.height)
            path.close()
        }
        drawPath(path, color)
    }
}