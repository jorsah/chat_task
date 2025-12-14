package com.example.chattask.ui.screens.chats.gallery

import android.Manifest
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.chattask.R
import com.example.chattask.ui.theme.Blue
import com.example.chattask.ui.theme.Dimens

@Composable
fun GalleryBottomSheet(
    galleryViewModel: GalleryViewModel = hiltViewModel(),
    onDismiss: () -> Unit,
    onSend: (List<String>) -> Unit,
    onFileSelected: (Uri, String) -> Unit
) {
    val images by galleryViewModel.images.collectAsState()
    val selectedImages by galleryViewModel.selectedImages.collectAsState()
    val currentView by galleryViewModel.currentView.collectAsState()
    val context = LocalContext.current
    var capturedImageUri by remember { mutableStateOf<Uri?>(null) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            galleryViewModel.setCurrentView(BottomSheetView.CAMERA)
        }
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            val fileName = context.contentResolver.query(it, null, null, null, null)?.use { cursor ->
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                cursor.moveToFirst()
                cursor.getString(nameIndex)
            } ?: context.getString(R.string.unknown_file)
            onFileSelected(it, fileName)
            onDismiss()
        }
    }

    LaunchedEffect(Unit) {
        galleryViewModel.fetchImages(context.contentResolver)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        when (currentView) {
            BottomSheetView.GALLERY -> {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = Dimens.ComponentSize.galleryGridMinSize),
                    modifier = Modifier.height(Dimens.ComponentSize.galleryGridHeight)
                ) {
                    items(images) { imageUri ->
                        Box(
                            modifier = Modifier
                                .height(Dimens.ComponentSize.galleryItemHeight)
                                .padding(Dimens.Gallery.itemPadding)
                                .clickable { galleryViewModel.onImageSelected(imageUri) }
                        ) {
                            AsyncImage(
                                model = imageUri,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            if (selectedImages.contains(imageUri)) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color.Black.copy(alpha = 0.5f))
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = stringResource(id = R.string.selected),
                                        tint = Color.White,
                                        modifier = Modifier.align(Alignment.Center)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            BottomSheetView.CAMERA -> {
                if (capturedImageUri == null) {
                    CameraScreen { uri ->
                        capturedImageUri = uri
                    }
                } else {
                    Box(modifier = Modifier.height(Dimens.ComponentSize.galleryGridHeight)) {
                        AsyncImage(
                            model = capturedImageUri,
                            contentDescription = stringResource(id = R.string.captured_image),
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
            BottomSheetView.FILES -> {
                LaunchedEffect(Unit) {
                    filePickerLauncher.launch(arrayOf("*/*"))
                }
                Box(
                    modifier = Modifier
                        .height(Dimens.ComponentSize.galleryGridHeight)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(id = R.string.opening_file_picker))
                }
            }
            else -> {}
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.Gallery.actionsRowPadding),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row {
                IconButton(onClick = { galleryViewModel.setCurrentView(BottomSheetView.GALLERY) }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_image),
                        contentDescription = stringResource(id = R.string.gallery),
                        tint = if (currentView == BottomSheetView.GALLERY) Blue else Color.Gray
                    )
                }
                IconButton(onClick = { cameraPermissionLauncher.launch(Manifest.permission.CAMERA) }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_video_swap_camera),
                        contentDescription = stringResource(id = R.string.camera),
                        tint = if (currentView == BottomSheetView.CAMERA) Blue else Color.Gray
                    )
                }
                IconButton(onClick = { galleryViewModel.setCurrentView(BottomSheetView.FILES) }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_file),
                        contentDescription = stringResource(id = R.string.files),
                        tint = if (currentView == BottomSheetView.FILES) Blue else Color.Gray
                    )
                }
                IconButton(onClick = { /* Handle location */ }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_location),
                        contentDescription = stringResource(id = R.string.location)
                    )
                }
            }
            if (currentView == BottomSheetView.GALLERY) {
                Button(
                    onClick = {
                        onSend(selectedImages)
                        galleryViewModel.clearSelectedImages()
                        onDismiss()
                    },
                    enabled = selectedImages.isNotEmpty()
                ) {
                    Text(stringResource(id = R.string.send))
                }
            } else if (currentView == BottomSheetView.CAMERA && capturedImageUri != null) {
                Row {
                    Button(onClick = { capturedImageUri = null }) {
                        Text(stringResource(id = R.string.retake))
                    }
                    Spacer(modifier = Modifier.width(Dimens.Gallery.actionsRowSpacerWidth))
                    Button(onClick = {
                        onSend(listOf(capturedImageUri.toString()))
                        onDismiss()
                    }) {
                        Text(stringResource(id = R.string.send))
                    }
                }
            }
        }
    }
}