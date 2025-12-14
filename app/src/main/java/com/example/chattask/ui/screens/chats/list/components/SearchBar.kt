package com.example.chattask.ui.screens.chats.list.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.chattask.R
import com.example.chattask.ui.theme.Blue
import com.example.chattask.ui.theme.Dimens
import com.example.chattask.ui.theme.SearchBarBg

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val enabled = true
    val singleLine = true

    BasicTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChanged,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.Padding.large, vertical = Dimens.Padding.small)
            .height(Dimens.ComponentSize.textFieldHeight),
        singleLine = singleLine,
        enabled = enabled,
        textStyle = TextStyle.Default.copy(
            fontSize = Dimens.FontSize.medium,
            color = Color.Black // Ensure text color is set here for BasicTextField
        ),
        interactionSource = interactionSource,
        // BasicTextField handles the cursor color via brush
        cursorBrush = SolidColor(Blue),
        decorationBox = { innerTextField ->
            TextFieldDefaults.DecorationBox(
                value = searchQuery,
                innerTextField = innerTextField,
                enabled = enabled,
                singleLine = singleLine,
                visualTransformation = VisualTransformation.None,
                interactionSource = interactionSource,
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.search),
                        color = Color.Gray,
                        fontSize = Dimens.FontSize.large
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = stringResource(id = R.string.search_icon),
                        tint = Color.Gray
                    )
                },
                shape = RoundedCornerShape(Dimens.ComponentSize.textFieldCornerRadius),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = SearchBarBg,
                    unfocusedContainerColor = SearchBarBg,
                    disabledContainerColor = SearchBarBg,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Blue
                ),
                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
            )
        }
    )
}