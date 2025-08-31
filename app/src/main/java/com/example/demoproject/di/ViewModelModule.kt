package com.example.demoproject.di

import com.example.demoproject.presentation.screens.connectivity.ConnectivityViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::ConnectivityViewModel)
}