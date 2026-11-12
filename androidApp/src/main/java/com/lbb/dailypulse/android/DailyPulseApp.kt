package com.lbb.dailypulse.android

import android.app.Application
import com.lbb.dailypulse.android.di.viewModelModule
import com.lbb.dailypulse.di.sharedKoinModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class DailyPulseApp : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin(){
        val modules = sharedKoinModule + viewModelModule

        startKoin {
            androidContext(this@DailyPulseApp)
            modules(modules)
        }
    }

}