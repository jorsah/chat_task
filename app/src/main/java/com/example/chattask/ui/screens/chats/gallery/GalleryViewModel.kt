package com.example.chattask.ui.screens.chats.gallery

import android.content.ContentResolver
import android.provider.MediaStore
import androidx.lifecycle.viewModelScope
import com.example.chattask.ui.base.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class BottomSheetView {
    GALLERY,
    CAMERA,
    FILES
}

class GalleryViewModel : BaseViewModel() {

    private val _images = MutableStateFlow<List<String>>(emptyList())
    val images = _images.asStateFlow()

    private val _selectedImages = MutableStateFlow<List<String>>(emptyList())
    val selectedImages = _selectedImages.asStateFlow()

    private val _currentView = MutableStateFlow(BottomSheetView.GALLERY)
    val currentView = _currentView.asStateFlow()

    fun fetchImages(contentResolver: ContentResolver) {
        viewModelScope.launch {
            val imageUris = mutableListOf<String>()
            val projection = arrayOf(MediaStore.Images.Media._ID)
            val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC"

            contentResolver.query(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                projection,
                null,
                null,
                sortOrder
            )?.use { cursor ->
                val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idColumn)
                    val contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.buildUpon()
                        .appendPath(id.toString()).build()
                    imageUris.add(contentUri.toString())
                }
            }
            _images.value = imageUris
        }
    }

    fun onImageSelected(imageUri: String) {
        if (_selectedImages.value.contains(imageUri)) {
            _selectedImages.value -= imageUri
        } else {
            _selectedImages.value += imageUri
        }
    }

    fun clearSelectedImages() {
        _selectedImages.value = emptyList()
    }

    fun setCurrentView(view: BottomSheetView) {
        _currentView.value = view
    }
}