package com.lbb.dailypulse.article.di

import com.lbb.dailypulse.article.ArticleService
import com.lbb.dailypulse.article.ArticleUseCase
import com.lbb.dailypulse.article.ArticleViewModel
import org.koin.dsl.module

val articleModule = module {
    single<ArticleUseCase> { ArticleUseCase(get()) }
    single<ArticleService> { ArticleService(get()) }
//    single<ArticleViewModel> { ArticleViewModel(get()) }
}