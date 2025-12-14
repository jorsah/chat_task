package com.example.chattask.ui.screens.chats.list.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import com.example.chattask.R
import com.example.chattask.domain.models.Chat
import com.example.chattask.ui.theme.AvatarPurple
import com.example.chattask.ui.theme.Dimens

@Composable
fun ChatItemRow(chat: Chat, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = Dimens.Padding.large, vertical = Dimens.ComponentSize.chatItemRowHeight),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(Dimens.IconSize.extraLarge2)
                .clip(CircleShape)
                .background(AvatarPurple),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = chat.icon?: Icons.Default.Person,
                contentDescription = stringResource(id = R.string.chat_icon),
                tint = Color.DarkGray,
                modifier = Modifier.size(Dimens.IconSize.extraLarge3)
            )
        }

        Spacer(modifier = Modifier.width(Dimens.Padding.medium))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = chat.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = Dimens.FontSize.extraLarge2,
                    color = Color.Black
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = chat.messages.lastOrNull()?.timestamp ?: "",
                        color = Color.Gray,
                        fontSize = Dimens.FontSize.small,
                        modifier = Modifier.padding(end = Dimens.Padding.small)
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = stringResource(id = R.string.arrow),
                        tint = Color.LightGray,
                        modifier = Modifier.size(Dimens.IconSize.small)
                    )
                }
            }

            Spacer(modifier = Modifier.height(Dimens.Padding.extraSmall))

            Text(
                text = chat.messages.lastOrNull()?.content ?: stringResource(id = R.string.no_messages),
                color = Color.Gray,
                fontSize = Dimens.FontSize.large,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
