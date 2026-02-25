package com.clipvault.android.ui.capture

data class CaptureUiState(
    val isRecording: Boolean = false,
    val elapsedSeconds: Int = 0,
    val savedSuccessfully: Boolean = false,
    val errorMessage: String? = null
)
