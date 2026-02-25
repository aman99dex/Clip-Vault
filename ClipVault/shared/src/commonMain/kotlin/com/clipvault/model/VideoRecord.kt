package com.clipvault.model

data class VideoRecord(
    val id: Long,
    val filePath: String,
    val durationSeconds: Long,
    val createdAt: Long
)
