package com.example.thamanyah.data.remote

import com.example.thamanyah.data.model.PodcastItem
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("home_sections")
    suspend fun getHomeSections(): PodcastItem

    @GET("search")
    suspend fun searchContent(
        @Query("q") query: String
    ): PodcastItem
}
