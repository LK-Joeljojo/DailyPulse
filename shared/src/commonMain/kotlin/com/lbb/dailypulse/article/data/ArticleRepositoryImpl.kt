package com.lbb.dailypulse.article.data

import com.lbb.dailypulse.article.domain.Article
import com.lbb.dailypulse.article.domain.ArticleRepository
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.math.abs

class ArticleRepositoryImpl(
    private  val dataSources: ArticleDataSources,
    private  val service: ArticleService
): ArticleRepository {

    override suspend fun getArticle(forceFetch: Boolean): List<Article> {
        if(forceFetch){
            dataSources.clearArticles()
            return  mapArticle(fetchArticles())
        }
        val articlesDb = dataSources.getAllArticles()
        println("Nombre d'articles dans la bd local ${articlesDb.size} ")

        if (articlesDb.isEmpty()) {
            return mapArticle(fetchArticles())
        }
        return mapArticle(articlesDb)
    }

    private suspend fun fetchArticles(): List<ArticleRaw> {
        val fetchedArticles = service.fetchArticles()
        dataSources.insertArticles(fetchedArticles)
        return fetchedArticles
    }

    private fun mapArticle(articleRaw: List<ArticleRaw>): List<Article> = articleRaw.map { raw ->
        Article(
            raw.imageUrl
                ?: "https://images.ft.com/v3/image/raw/https%3A%2F%2Fd1e00ek4ebabms.cloudfront.net%2Fproduction%2F8d1fd651-871b-4c99-b974-d45192853d70.jpg?source=next-barrier-page&fit=scale-down&quality=highest&width=700&dpr=1",
            raw.title,
            raw.desc ?: "Click to find out more",
            getDaysAgoString(raw.date),
        )
    }

    private fun getDaysAgoString(date: String): String {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        val days = today.daysUntil(
            Instant.parse(date).toLocalDateTime(TimeZone.currentSystemDefault()).date
        )
        val result = when{
            abs(days) > 1 -> "${abs(days)} days ago"
            abs(days) == 1 -> "Yesterday"
            else -> "Today"
        }
        return result
    }
}