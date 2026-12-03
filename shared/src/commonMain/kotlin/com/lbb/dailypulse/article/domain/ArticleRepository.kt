package com.lbb.dailypulse.article.domain

interface ArticleRepository {
    suspend fun getArticle(forceFetch: Boolean): List<ArticleRaw>
}