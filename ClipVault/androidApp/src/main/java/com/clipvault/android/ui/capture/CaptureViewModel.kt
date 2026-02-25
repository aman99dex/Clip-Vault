package com.clipvault.android.ui.capture

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.camera.video.*
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clipvault.repository.VideoRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.io.File

class CaptureViewModel(
    private val videoRepository: VideoRepository
) : ViewModel() {

    companion object {
        const val MAX_DURATION_SECONDS = 20
    }

    private val _uiState = MutableStateFlow(CaptureUiState())
    val uiState: StateFlow<CaptureUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var recording: Recording? = null
    private var currentOutputFile: File? = null

    fun startRecording(context: Context, outputFile: File) {
        if (_uiState.value.isRecording) return

        currentOutputFile = outputFile

        try {
            val recorder = Recorder.Builder()
                .setQualitySelector(QualitySelector.from(Quality.HD))
                .build()

            val videoCapture = VideoCapture.withOutput(recorder)

            val mediaStoreOutput = FileOutputOptions.Builder(outputFile).build()

            val pendingRecording = recorder.prepareRecording(context, mediaStoreOutput)

            // Add audio if permission granted
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO)
                == PackageManager.PERMISSION_GRANTED
            ) {
                pendingRecording.withAudioEnabled()
            }

            recording = pendingRecording.start(ContextCompat.getMainExecutor(context)) { event ->
                when (event) {
                    is VideoRecordEvent.Finalize -> {
                        if (event.hasError()) {
                            _uiState.update { it.copy(errorMessage = "Recording failed") }
                        } else {
                            // Save metadata to database
                            val duration = _uiState.value.elapsedSeconds.toLong()
                            viewModelScope.launch(Dispatchers.IO) {
                                videoRepository.insertVideo(
                                    filePath = outputFile.absolutePath,
                                    durationSeconds = duration,
                                    createdAt = System.currentTimeMillis()
                                )
                                _uiState.update {
                                    it.copy(
                                        isRecording = false,
                                        elapsedSeconds = 0,
                                        savedSuccessfully = true
                                    )
                                }
                            }
                        }
                    }
                    else -> {}
                }
            }

            _uiState.update { it.copy(isRecording = true, elapsedSeconds = 0) }
            startTimer()

        } catch (e: Exception) {
            e.printStackTrace()
            _uiState.update { it.copy(errorMessage = "Failed to start recording: ${e.message}") }
        }
    }

    fun stopRecording() {
        timerJob?.cancel()
        timerJob = null
        recording?.stop()
        recording = null
    }

    fun resetSaveState() {
        _uiState.update { it.copy(savedSuccessfully = false) }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (isActive && _uiState.value.elapsedSeconds < MAX_DURATION_SECONDS) {
                delay(1000L)
                _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }

                // Auto-stop at max duration
                if (_uiState.value.elapsedSeconds >= MAX_DURATION_SECONDS) {
                    stopRecording()
                    break
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        recording?.stop()
    }
}
