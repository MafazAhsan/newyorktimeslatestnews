package com.example.newyorktimeslatestnews.data


import com.example.newyorktimeslatestnews.data.entity.NewsResponse
import javax.inject.Inject


interface INYTNewsService {
    suspend fun getNYTTopNews(): Resource<NewsResponse>
}


class NYTNewsServiceImpl @Inject constructor(
    private val nytNewsService: NYTNewsService
):INYTNewsService {

    override suspend fun getNYTTopNews() : Resource<NewsResponse>{
        return try {
            val response = nytNewsService.getNYTTopNews(
                api_key = BuildConfig.API_KEY
            )
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Resource.Success(body)
                } else {
                    Resource.Error("Something went wrong")
                }
            } else {
                Resource.Error("HTTP Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage ?: "Unknown error"}")
        }

    }


}


sealed class Resource<T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error<T>(val message: String) : Resource<T>()
    data class Loading<T>(val isLoading: Boolean = true) : Resource<T>()
}
