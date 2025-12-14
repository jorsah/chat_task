package com.example.chattask.ui.screens.chats.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.chattask.ui.base.BaseScreen
import com.example.chattask.ui.screens.chats.list.components.ChatItemRow
import com.example.chattask.ui.screens.chats.list.components.ChatScreenHeader
import com.example.chattask.ui.screens.chats.list.components.SearchBar
import com.example.chattask.ui.theme.Dimens
import com.example.chattask.ui.theme.SeparatorColor

@Composable
fun ChatsScreen(
    navController: NavController,
    viewModel: ChatsViewModel = hiltViewModel()
) {
    BaseScreen(navController = navController, viewModel = viewModel) {
        val searchQuery by viewModel.searchQuery.collectAsState()
        val chats by viewModel.chats.collectAsState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            ChatScreenHeader()
            SearchBar(
                searchQuery = searchQuery,
                onSearchQueryChanged = { viewModel.onSearchQueryChanged(it) }
            )

            Spacer(modifier = Modifier.height(Dimens.Padding.small))

            LazyColumn {
                items(chats) { chat ->
                    ChatItemRow(chat) {
                        viewModel.onChatItemClick(chat.id)
                    }
                    HorizontalDivider(
                        modifier = Modifier.padding(start = Dimens.Padding.extraLarge3),
                        thickness = Dimens.ComponentSize.dividerThickness,
                        color = SeparatorColor
                    )
                    Spacer(modifier = Modifier.height(Dimens.Padding.small))
                }
            }
        }
    }
}