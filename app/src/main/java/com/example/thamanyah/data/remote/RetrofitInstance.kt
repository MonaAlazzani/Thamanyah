package com.example.thamanyah.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstances {

    val homeApiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://api-v2-b2sit6oh3a-uc.a.run.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    val searchApiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://mock.apidog.com/m1/735111-711675-default/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
