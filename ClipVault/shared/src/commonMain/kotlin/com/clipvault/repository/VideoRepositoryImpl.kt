package com.clipvault.repository

import com.clipvault.db.ClipVaultDatabase
import com.clipvault.model.VideoRecord

class VideoRepositoryImpl(
    private val database: ClipVaultDatabase
) : VideoRepository {

    private val queries = database.clipVaultDatabaseQueries

    override fun getAllVideos(): List<VideoRecord> {
        return queries.selectAll().executeAsList().map { record ->
            VideoRecord(
                id = record.id,
                filePath = record.file_path,
                durationSeconds = record.duration_seconds,
                createdAt = record.created_at
            )
        }
    }

    override fun insertVideo(filePath: String, durationSeconds: Long, createdAt: Long): Long {
        queries.insertVideo(
            file_path = filePath,
            duration_seconds = durationSeconds,
            created_at = createdAt
        )
        // Return the last inserted row ID
        return queries.selectAll().executeAsList().firstOrNull()?.id ?: -1
    }

    override fun deleteVideo(id: Long) {
        queries.deleteById(id)
    }

    override fun getVideoById(id: Long): VideoRecord? {
        return queries.selectById(id).executeAsOneOrNull()?.let { record ->
            VideoRecord(
                id = record.id,
                filePath = record.file_path,
                durationSeconds = record.duration_seconds,
                createdAt = record.created_at
            )
        }
    }
}
