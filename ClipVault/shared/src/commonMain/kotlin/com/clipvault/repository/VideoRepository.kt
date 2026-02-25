package com.clipvault.repository

import com.clipvault.model.VideoRecord

interface VideoRepository {
    fun getAllVideos(): List<VideoRecord>
    fun insertVideo(filePath: String, durationSeconds: Long, createdAt: Long): Long
    fun deleteVideo(id: Long)
    fun getVideoById(id: Long): VideoRecord?
}
