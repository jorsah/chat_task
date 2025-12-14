package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.chattask.R
import com.example.chattask.domain.models.Message
import com.example.chattask.domain.models.MessageType
import com.example.chattask.ui.theme.Blue
import com.example.chattask.ui.theme.TextGray

@Composable
fun BubbleContent(message: Message) {
    Column(modifier = Modifier.padding(12.dp)) {
        when (message.messageType) {
            MessageType.TEXT -> {
                Text(
                    text = message.content,
                    color = Color.Black,
                    fontSize = 16.sp
                )
            }

            MessageType.IMAGE -> {
                AsyncImage(
                    model = message.content,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            MessageType.FILE -> {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.MailOutline,
                        contentDescription = "File",
                        tint = Blue
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = message.fileName ?: "File",
                            color = Color.Black,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.align(Alignment.End),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (message.isEdited) {
                Text(
                    "edited",
                    fontSize = 10.sp,
                    color = TextGray
                )
                Spacer(modifier = Modifier.width(4.dp))
            }

            Text(
                text = message.timestamp,
                fontSize = 11.sp,
                color = if (message.isMyMessage) Blue.copy(alpha = 0.8f) else TextGray
            )

            if (message.isMyMessage) {
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    painter = painterResource(R.drawable.ic_read),
                    contentDescription = "Read",
                    tint = Blue,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}
