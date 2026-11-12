package com.lbb.dailypulse.di

import com.lbb.dailypulse.article.di.articleModule

val sharedKoinModule = listOf(
    articleModule,
    networkModule
)