package com.example.jetnews.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class NewsResponseDto(
    @SerialName("articles")
    val articles: List<ArticleDto>,
)
@Serializable
data class ArticleDto(
    @SerialName("content")
    val content: String = "",
    @SerialName("source")
    val source: SourceDto = SourceDto(),
    @SerialName("title")
    val title: String = "",
    @SerialName("author")
    val author: String? = "",
    @SerialName("url")
    val url: String = "",
    @SerialName("urlToImage")
    val urlToImage: String? = "",
)

@Serializable
data class SourceDto(
    @SerialName("name")
    val name: String = "",
)