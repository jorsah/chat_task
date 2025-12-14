package com.example.chattask.ui.screens.chats.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.chattask.R
import com.example.chattask.domain.models.MessageType
import com.example.chattask.ui.theme.DestructiveColor
import com.example.chattask.ui.theme.Dimens
import com.example.chattask.ui.theme.DividerColor
import com.example.chattask.ui.theme.MenuBgColor

@Composable
fun ReactionsRow(onReact: (String) -> Unit) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(Dimens.ComponentSize.reactionsRowCornerRadius))
            .background(Color.White)
            .padding(
                horizontal = Dimens.ReactionsRow.horizontalPadding,
                vertical = Dimens.ReactionsRow.verticalPadding
            ),
        horizontalArrangement = Arrangement.spacedBy(Dimens.ReactionsRow.spacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        listOf("👍", "👎", "❤️", "😂", "😢", "😮").forEach { emoji ->
            Text(
                text = emoji,
                fontSize = Dimens.ReactionsRow.emojiSize,
                modifier = Modifier.clickable { onReact(emoji) })
        }
    }
}

@Composable
fun ActionList(
    isMyMessage: Boolean,
    messageType: MessageType,
    onReply: () -> Unit,
    onCopy: () -> Unit,
    onForward: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onSelect: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(Dimens.ComponentSize.actionListWidth)
            .clip(RoundedCornerShape(Dimens.ComponentSize.actionListCornerRadius))
            .background(MenuBgColor)
    ) {
        ActionMenuItem(text = stringResource(id = R.string.reply), onClick = onReply)
        MenuDivider()
        if (messageType == MessageType.TEXT) {
            ActionMenuItem(text = stringResource(id = R.string.copy), onClick = onCopy)
            MenuDivider()
        }
        ActionMenuItem(text = stringResource(id = R.string.forward), onClick = onForward)
        if (isMyMessage) {
            MenuDivider()
            if (messageType == MessageType.TEXT) {
                ActionMenuItem(text = stringResource(id = R.string.edit), onClick = onEdit)
                MenuDivider()
            }
            ActionMenuItem(
                text = stringResource(id = R.string.delete),
                textColor = DestructiveColor,
                onClick = onDelete
            )
        } else {
            MenuDivider()
            ActionMenuItem(text = stringResource(id = R.string.select), onClick = onSelect)
        }
    }
}

@Composable
private fun ActionMenuItem(text: String, textColor: Color = Color.Black, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                horizontal = Dimens.ActionMenuItem.horizontalPadding,
                vertical = Dimens.ActionMenuItem.verticalPadding
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = text,
            fontSize = Dimens.ActionMenuItem.fontSize,
            color = textColor,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
private fun MenuDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = Dimens.MenuDivider.startPadding),
        thickness = Dimens.ComponentSize.menuDividerThickness,
        color = DividerColor
    )
}