package com.lbb.dailypulse.article.data

import com.lbb.dailypulse.article.domain.ArticleRaw
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ArticleService (private val httpClient: HttpClient) {

    private val country = "us"
    private val category = "business"
    private val apiKey = "5179dcf1f4f542bdaff8706b558bc955"

    suspend fun fetchArticles(): List<ArticleRaw>{
        val response: ArticleResponse = httpClient.get ("https://newsapi.org/v2/top-headlines?country=$country&category=$category&apiKey=$apiKey").body()
        return response.articles
    }
}