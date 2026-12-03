//package com.lbb.dailypulse.article
//
//class ArticleDataSource(private val database: DailyPulseDatabase) {
//}
//fun getAllArticles() : List<ArticleRaw> = database.dailyPulseDatabaseQueries.selectAllArticle(:: mapToArticleRaw).executeAsList()
//
//private fun mapToArticleRaw(
//    title: String,
//    desc: String?,
//    date: String,
//    url: String?,
//    ): ArticleRaw = ArticleRaw(title,desc,date,url)
package com.lbb.dailypulse.article.data

import com.lbb.dailypulse.article.domain.ArticleRaw
import com.lbb.dailypulse.db.DailyPulseDatabase

class ArticleDataSources(
    private val database: DailyPulseDatabase
) {

    fun getAllArticles(): List<ArticleRaw> {

        return database.dailyPulseDatabaseQueries
            .selectAllArticles(::mapToArticleRaw)
            .executeAsList()
    }

    fun insertArticles(articles: List<ArticleRaw>) {
        database.dailyPulseDatabaseQueries.transaction{
            articles.forEach { articleRaw ->
                insertArticle(articleRaw)
            }
        }
    }
    fun clearArticles() = database.dailyPulseDatabaseQueries.removeAllArticles()
    private fun insertArticle(articleRaw: ArticleRaw){
        database.dailyPulseDatabaseQueries.insertArticle(
            articleRaw.title,
            articleRaw.desc,
            articleRaw.date,
            articleRaw.imageUrl,
            )
    }

    private fun mapToArticleRaw(
        title: String,
        desc: String?,
        date: String,
        url: String?
    ): ArticleRaw {

        return ArticleRaw(
            title = title,
            desc = desc,
            date = date,
            imageUrl = url
        )
    }
}