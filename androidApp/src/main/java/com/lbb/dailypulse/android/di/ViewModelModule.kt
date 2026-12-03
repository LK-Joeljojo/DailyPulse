package com.lbb.dailypulse.android.di

import com.lbb.dailypulse.article.presentation.ArticleViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { ArticleViewModel(get ()) }
}