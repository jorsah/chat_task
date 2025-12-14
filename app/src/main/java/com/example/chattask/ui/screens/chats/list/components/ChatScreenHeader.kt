package com.example.chattask.ui.screens.chats.list.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.chattask.R
import com.example.chattask.ui.theme.Blue
import com.example.chattask.ui.theme.Dimens

@Composable
fun ChatScreenHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.Padding.large, vertical = Dimens.Padding.extraLarge2),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(id = R.string.edit),
            color = Blue,
            fontSize = Dimens.FontSize.extraLarge2
        )
        Text(
            text = stringResource(id = R.string.chats),
            fontSize = Dimens.FontSize.extraLarge2,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(id = R.string.calls),
                color = Blue,
                fontSize = Dimens.FontSize.extraLarge2,
                modifier = Modifier.padding(end = Dimens.Padding.small)
            )
            Icon(
                painter = painterResource(R.drawable.ic_shape),
                contentDescription = stringResource(id = R.string.compose),
                tint = Blue,
                modifier = Modifier.size(Dimens.IconSize.medium)
            )
        }
    }
}
