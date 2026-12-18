package com.lbb.dailypulse.article.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import com.lbb.dailypulse.BuildKonfig
class ArticleService (private val httpClient: HttpClient) {

    private val country = "us"
    private val category = "business"
    private val apiKey = BuildKonfig.NEWS_API_KEY

    suspend fun fetchArticles(): List<ArticleRaw>{
        val response: ArticleResponse = httpClient.get ("https://newsapi.org/v2/top-headlines?country=$country&category=$category&apiKey=$apiKey").body()
        return response.articles
    }
}