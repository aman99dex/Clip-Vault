package com.clipvault.android.ui.gallery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clipvault.model.VideoRecord
import com.clipvault.repository.VideoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GalleryViewModel(
    private val videoRepository: VideoRepository
) : ViewModel() {

    private val _videos = MutableStateFlow<List<VideoRecord>>(emptyList())
    val videos: StateFlow<List<VideoRecord>> = _videos.asStateFlow()

    init {
        loadVideos()
    }

    fun loadVideos() {
        viewModelScope.launch(Dispatchers.IO) {
            _videos.value = videoRepository.getAllVideos()
        }
    }
}
