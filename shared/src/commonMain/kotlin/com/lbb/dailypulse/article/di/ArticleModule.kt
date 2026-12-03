package com.lbb.dailypulse.article.di

import com.lbb.dailypulse.article.data.ArticleDataSources
import com.lbb.dailypulse.article.data.ArticleRepositoryImpl
import com.lbb.dailypulse.article.data.ArticleService
import com.lbb.dailypulse.article.domain.ArticleRepository
import com.lbb.dailypulse.article.domain.ArticleUseCase
import org.koin.dsl.module

val articleModule = module {
    single<ArticleUseCase> { ArticleUseCase(get()) }
    single<ArticleService> { ArticleService(get()) }
//    single<ArticleViewModel> { ArticleViewModel(get()) }
    single<ArticleDataSources> { ArticleDataSources(get()) }
    single<ArticleRepository> { ArticleRepositoryImpl(get(), get()) }

}