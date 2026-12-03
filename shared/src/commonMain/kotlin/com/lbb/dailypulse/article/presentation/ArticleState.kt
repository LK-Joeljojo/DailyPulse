package com.lbb.dailypulse.article.presentation

import com.lbb.dailypulse.article.domain.Article

// data class en klotin une classe qui va contenir que des donnees
data class ArticleState (
    val articles : List<Article> = listOf(),
    val loading : Boolean = false,
    val error : String? = null
)