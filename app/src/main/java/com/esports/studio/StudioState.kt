package com.esports.studio

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class StudioRepository {
    var streamKey by mutableStateOf("")
    var isStreaming by mutableStateOf(false)
    var selectedProfile by mutableStateOf("Мой эфир")
    var bitrate by mutableStateOf(6000)
    var resolution by mutableStateOf("720p")

    fun toggleStream() {
        if (streamKey.isNotBlank()) {
            isStreaming = !isStreaming
        }
    }
}
