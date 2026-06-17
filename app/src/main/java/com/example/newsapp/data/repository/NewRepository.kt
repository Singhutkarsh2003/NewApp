package com.example.newsapp.data.repository

import com.example.newsapp.data.api.RetrofitInstance
import com.example.newsapp.data.model.NewsResponse
import com.example.newsapp.utils.Constants
import retrofit2.Response


class NewsRepository {

    suspend fun  getTopHeadlines(): Response<NewsResponse> {
        return RetrofitInstance.api.getTopHeadlines(
            apiKey = Constants.API_KEY
        )
    }
}