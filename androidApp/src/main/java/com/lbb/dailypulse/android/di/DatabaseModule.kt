package com.lbb.dailypulse.android.di

import app.cash.sqldelight.db.SqlDriver
import com.lbb.dailypulse.db.DailyPulseDatabase
import com.lbb.dailypulse.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> { DatabaseDriverFactory(androidContext()).createDriver() }
        single<DailyPulseDatabase> { DailyPulseDatabase(get()) }
}