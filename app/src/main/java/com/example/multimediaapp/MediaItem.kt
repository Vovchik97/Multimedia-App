package com.example.multimediaapp

enum class MediaType { AUDIO, VIDEO}

data class MediaItem(
    val title: String,
    val fileName: String,
    val type: MediaType
)