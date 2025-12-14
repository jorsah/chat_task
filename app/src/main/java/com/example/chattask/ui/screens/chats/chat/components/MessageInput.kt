package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import com.example.chattask.R
import com.example.chattask.ui.theme.Blue
import com.example.chattask.ui.theme.Dimens
import com.example.chattask.ui.theme.TextGray

@Composable
fun MessageInput(onAttachFileClick: () -> Unit, onSendMessage: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    val iconParams = remember(text) {
        if (text.isNotEmpty())
            R.drawable.ic_messages_send to Blue
        else R.drawable.ic_voice_mail to TextGray
    }

    Surface(color = Color.White, modifier = Modifier.imePadding()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = Dimens.MessageInput.horizontalPadding,
                    vertical = Dimens.MessageInput.verticalPadding
                ),
            verticalAlignment = Alignment.Bottom
        ) {
            IconButton(
                onClick = onAttachFileClick,
                modifier = Modifier
                    .padding(bottom = Dimens.MessageInput.iconPadding)
                    .size(Dimens.MessageInput.iconSize)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_attach),
                    stringResource(id = R.string.attach),
                    tint = TextGray,
                )
            }
            Spacer(modifier = Modifier.width(Dimens.MessageInput.spacerWidth))
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(Dimens.MessageInput.textFieldCornerRadius))
                    .background(Color(0xFFF2F2F7))
                    .padding(
                        horizontal = Dimens.MessageInput.textFieldHorizontalPadding,
                        vertical = Dimens.MessageInput.textFieldVerticalPadding
                    )
            ) {
                if (text.isEmpty()) Text(
                    stringResource(id = R.string.message),
                    color = TextGray,
                    fontSize = Dimens.MessageInput.textFieldFontSize
                )
                BasicTextField(
                    value = text,
                    onValueChange = { text = it },
                    textStyle = TextStyle(
                        fontSize = Dimens.MessageInput.textFieldFontSize,
                        color = Color.Black
                    ),
                    cursorBrush = SolidColor(Blue),
                    maxLines = Dimens.MessageInput.maxLines
                )
            }
            Spacer(modifier = Modifier.width(Dimens.MessageInput.spacerWidth))

            IconButton(
                onClick = {
                    if (text.isNotEmpty()) {
                        onSendMessage(text); text = ""
                    }
                }, modifier = Modifier
                    .padding(bottom = Dimens.MessageInput.iconPadding)
                    .size(Dimens.MessageInput.iconSize)
            ) {
                Icon(
                    painter = painterResource(iconParams.first),
                    stringResource(id = R.string.send),
                    tint = iconParams.second,
                )
            }
        }
    }
}