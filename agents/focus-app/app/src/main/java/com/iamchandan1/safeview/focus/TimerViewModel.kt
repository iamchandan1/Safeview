package com.iamchandan1.safeview.focus

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {
    private var timerJob: Job? = null

    private val _remainingMillis = MutableStateFlow(DEFAULT_DURATION_MS)
    val remainingMillis: StateFlow<Long> = _remainingMillis

    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning

    private val _cyclesCompleted = MutableStateFlow(0)
    val cyclesCompleted: StateFlow<Int> = _cyclesCompleted

    fun start(durationMillis: Long = _remainingMillis.value) {
        if (_isRunning.value) return
        _isRunning.value = true
        timerJob = viewModelScope.launch {
            var remaining = durationMillis
            _remainingMillis.value = remaining
            while (remaining > 0 && _isRunning.value) {
                delay(1000)
                remaining -= 1000
                if (remaining < 0) remaining = 0
                _remainingMillis.value = remaining
            }
            if (remaining <= 0L) {
                _isRunning.value = false
                _cyclesCompleted.value = _cyclesCompleted.value + 1
            }
        }
    }

    fun pause() {
        _isRunning.value = false
        timerJob?.cancel()
        timerJob = null
    }

    fun reset(durationMillis: Long = DEFAULT_DURATION_MS) {
        pause()
        _remainingMillis.value = durationMillis
    }

    companion object {
        const val DEFAULT_DURATION_MS: Long = 25 * 60 * 1000L // 25 minutes
    }
}
