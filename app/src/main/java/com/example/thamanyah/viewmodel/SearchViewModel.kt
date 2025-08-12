package com.example.thamanyah.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thamanyah.data.model.PodcastItem
import com.example.thamanyah.repository.PodcastRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SearchViewModel(private val repository: PodcastRepository) : ViewModel() {

    private val _searchResults = MutableStateFlow<PodcastItem?>(null)
    val searchResults: StateFlow<PodcastItem?> = _searchResults

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var searchJob: Job? = null

    fun search(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(200)
            if (query.isBlank()) {
                _searchResults.value = null
                return@launch
            }
            _isLoading.value = true
            try {
                val result = repository.searchContent(query)
                _searchResults.value = result
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "حدث خطأ"
            }
            _isLoading.value = false
        }
    }
}
