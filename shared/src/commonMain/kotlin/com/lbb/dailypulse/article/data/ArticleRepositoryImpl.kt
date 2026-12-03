package com.lbb.dailypulse.article.data

import com.lbb.dailypulse.article.domain.ArticleRaw
import com.lbb.dailypulse.article.domain.ArticleRepository

class ArticleRepositoryImpl(
    private  val dataSources: ArticleDataSources,
    private  val service: ArticleService
): ArticleRepository {

    override suspend fun getArticle(forceFetch: Boolean): List<ArticleRaw> {
        if(forceFetch){
            dataSources.clearArticles()
            return fetchArticles()
        }
        val articlesDb = dataSources.getAllArticles()
        println("Nombre d'articles dans la bd local ${articlesDb.size} ")

        if (articlesDb.isEmpty()) {
            return fetchArticles()
        }
        return articlesDb
    }

    private suspend fun fetchArticles(): List<ArticleRaw> {
        val fetchedArticles = service.fetchArticles()
        dataSources.insertArticles(fetchedArticles)
        return fetchedArticles
    }
}