package com.lbb.dailypulse.article.domain

import com.lbb.dailypulse.article.data.ArticleRepositoryImpl
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.math.abs

class ArticleUseCase (private val repository: ArticleRepository){

    suspend fun getArticle(forceFetch: Boolean): List<Article> {
        return repository.getArticle(forceFetch)
    }


}