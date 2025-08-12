package com.example.thamanyah.repository

import com.example.thamanyah.data.model.PodcastItem
import com.example.thamanyah.data.remote.RetrofitInstances

class PodcastRepository {
    suspend fun getHomeSections(): PodcastItem {
        return RetrofitInstances.homeApiService.getHomeSections()
    }

    suspend fun searchContent(query: String): PodcastItem {
        return RetrofitInstances.searchApiService.searchContent(query)
    }
}
