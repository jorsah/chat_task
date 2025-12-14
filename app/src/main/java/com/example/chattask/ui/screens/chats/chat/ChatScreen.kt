package com.example.chattask.ui.screens.chats.chat

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.AnnotatedString
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.chattask.domain.models.Chat
import com.example.chattask.ui.base.BaseScreen
import com.example.chattask.ui.screens.chats.chat.components.ChatTopBar
import com.example.chattask.ui.screens.chats.chat.components.MessageInput
import com.example.chattask.ui.screens.chats.chat.components.MessageList
import com.example.chattask.ui.screens.chats.chat.components.MessageSelectionOverlay
import com.example.chattask.ui.screens.chats.chat.model.SelectedMessageData
import com.example.chattask.ui.screens.chats.gallery.BottomSheetView
import com.example.chattask.ui.screens.chats.gallery.GalleryBottomSheet
import com.example.chattask.ui.screens.chats.gallery.GalleryViewModel
import com.example.chattask.ui.theme.Background

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    navController: NavController,
    chatViewModel: ChatViewModel = hiltViewModel(),
    galleryViewModel: GalleryViewModel = hiltViewModel()
) {
    BaseScreen(navController = navController, viewModel = chatViewModel) {
        val chat by chatViewModel.chat.collectAsState()
        chat?.let {
            InternalChatScreen(it, chatViewModel, galleryViewModel)
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun InternalChatScreen(
    chat: Chat,
    chatViewModel: ChatViewModel,
    galleryViewModel: GalleryViewModel
) {
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedMessageData by remember { mutableStateOf<SelectedMessageData?>(null) }

    val clipboardManager = LocalClipboardManager.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted -> if (isGranted) showBottomSheet = true }

    val permissionToRequest = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    val focusManager = LocalFocusManager.current

    LaunchedEffect(showBottomSheet, selectedMessageData) {
        if (showBottomSheet || selectedMessageData != null) {
            focusManager.clearFocus()
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Scaffold(
            topBar = { ChatTopBar(chat) { chatViewModel.backButton() } },
            bottomBar = {
                MessageInput(
                    onAttachFileClick = { permissionLauncher.launch(permissionToRequest) },
                    onSendMessage = { chatViewModel.sendMessage(it) }
                )
            },
            containerColor = Background
        ) { innerPadding ->
            MessageList(
                chat = chat,
                innerPadding = innerPadding,
                onLongPress = { message, y, height ->
                    selectedMessageData = SelectedMessageData(message, y, height)
                }
            )
        }

        selectedMessageData?.let { data ->
            MessageSelectionOverlay(
                selectedMessageData = data,
                onDismiss = { selectedMessageData = null },
                onReply = { selectedMessageData = null },
                onCopy = {
                    clipboardManager.setText(AnnotatedString(it))
                    selectedMessageData = null
                },
                onForward = { selectedMessageData = null },
                onEdit = { },
                onDelete = {
                    chatViewModel.deleteMessage(data.message.id)
                    selectedMessageData = null
                },
                onSelect = { selectedMessageData = null },
                onReact = {
                    chatViewModel.addReaction(data.message.id, it)
                    selectedMessageData = null
                }
            )
        }

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = {
                    showBottomSheet = false
                    galleryViewModel.setCurrentView(BottomSheetView.GALLERY)
                    galleryViewModel.clearSelectedImages()
                },
                containerColor = Color.White
            ) {
                GalleryBottomSheet(
                    galleryViewModel = galleryViewModel,
                    onDismiss = { showBottomSheet = false },
                    onSend = { chatViewModel.sendImages(it) },
                    onFileSelected = { uri, name -> chatViewModel.sendFile(uri, name) }
                )
            }
        }
    }
}