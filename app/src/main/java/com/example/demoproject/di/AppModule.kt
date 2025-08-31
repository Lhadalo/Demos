package com.example.demoproject.di

import com.example.demoproject.presentation.screens.connectivity.AndroidConnectivityObserver
import com.example.demoproject.presentation.screens.connectivity.ConnectivityObserver
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

val appModule = module {
    single<ConnectivityObserver> { AndroidConnectivityObserver(androidApplication()) }
}