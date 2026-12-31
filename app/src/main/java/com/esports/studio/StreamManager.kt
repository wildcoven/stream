package com.esports.studio

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class StreamManager {

    private val _isLive = MutableStateFlow(false)
    val isLive: StateFlow<Boolean> = _isLive.asStateFlow()

    private val _streamKey = MutableStateFlow("")
    val streamKey: StateFlow<String> = _streamKey.asStateFlow()

    fun setStreamKey(key: String) {
        _streamKey.value = key
    }

    fun startStream() {
        if (_streamKey.value.isNotBlank()) {
            _isLive.value = true
        }
    }

    fun stopStream() {
        _isLive.value = false
    }
}
