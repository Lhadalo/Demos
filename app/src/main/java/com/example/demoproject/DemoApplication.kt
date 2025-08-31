package com.example.demoproject

import android.app.Application
import com.example.demoproject.di.appModule
import com.example.demoproject.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class DemoApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        startKoin {
            androidContext(this@DemoApplication)
            androidLogger()
            modules(appModule, viewModelModule)
        }
    }
}