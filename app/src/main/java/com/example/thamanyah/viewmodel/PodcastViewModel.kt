package com.example.thamanyah.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thamanyah.data.model.PodcastItem
import com.example.thamanyah.repository.PodcastRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PodcastViewModel(private val repository: PodcastRepository) : ViewModel() {

    private val _podcastData = MutableStateFlow<PodcastItem?>(null)
    val podcastData: StateFlow<PodcastItem?> = _podcastData

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchHomeSections() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val data = repository.getHomeSections()
                _podcastData.value = data
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "حدث خطأ"
            }
            _isLoading.value = false
        }
    }
}
