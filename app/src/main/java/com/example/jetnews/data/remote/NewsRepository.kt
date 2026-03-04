package com.example.jetnews.data.remote

import android.util.Log

class NewsRepository {
    private val api = RetrofitInstance.api

    suspend fun getTopHeadlines(title: String): Result<NewsResponseDto> {
        return try {
            val response = api.loadArticles(title)
            Log.d("NewsRepository", "Article get: ${response.articles.size}")
            response.articles.forEachIndexed { i, article ->
                Log.d("NewsRepository", "[$i] Title: ${article.title}")
                Log.d("NewsRepository", "[$i] Content: ${article.content}")
            }
            Result.success(response)
        } catch (e: Exception) {
            Log.e("NewsRepository", "Error: ${e.message}")
            Result.failure(e)
        }
    }
}