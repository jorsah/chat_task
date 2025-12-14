package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.chattask.R
import com.example.chattask.domain.models.Chat
import com.example.chattask.ui.theme.Blue
import com.example.chattask.ui.theme.Dimens
import com.example.chattask.ui.theme.TextGray

@Composable
fun ChatTopBar(chat: Chat, onBackClick: () -> Unit) {
    Surface(
        color = Color.White.copy(alpha = 0.95f),
        shadowElevation = Dimens.ComponentSize.shadowElevation
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(Dimens.ComponentSize.topBarHeight)
                .padding(horizontal = Dimens.TopBar.horizontalPadding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {onBackClick() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    "Back",
                    tint = Blue
                )
            }
            Box(
                modifier = Modifier
                    .size(Dimens.TopBar.avatarSize)
                    .clip(CircleShape)
                    .background(Color(0xFFE6E6FA)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    chat.icon ?: Icons.Default.Person,
                    stringResource(id = R.string.user),
                    tint = Color.Gray,
                    modifier = Modifier.size(Dimens.TopBar.avatarSize)
                )
            }
            Spacer(modifier = Modifier.width(Dimens.TopBar.spacerWidth))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    chat.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = Dimens.TopBar.titleSize,
                    color = Color.Black
                )
                Text(
                    stringResource(id = R.string.last_seen_recently),
                    fontSize = Dimens.TopBar.subtitleSize,
                    color = TextGray
                )
            }
            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(R.drawable.ic_video_call),
                    stringResource(id = R.string.video),
                    tint = Blue,
                    modifier = Modifier.size(Dimens.TopBar.videoIconSize)
                )
            }
            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(R.drawable.ic_phone),
                    stringResource(id = R.string.call),
                    tint = Blue,
                    modifier = Modifier.size(Dimens.TopBar.callIconSize)
                )
            }
        }
    }
}