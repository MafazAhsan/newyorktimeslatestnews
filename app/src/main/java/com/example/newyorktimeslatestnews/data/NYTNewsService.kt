package com.example.newyorktimeslatestnews.data

import com.example.newyorktimeslatestnews.data.entity.NewsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NYTNewsService {

    @GET("svc/topstories/v2/home.json")
    suspend fun getNYTTopNews(
        @Query("api_key") api_key: String,
    ): Response<NewsResponse>
}