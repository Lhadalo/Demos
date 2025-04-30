package com.example.demoproject.presentation.screens.permission.manager

data class RequestPermissionsState(
    val permissions: List<String>,
    val requestPermissions: Boolean,
    val showRetryRational: Boolean = false,
    val rationals: List<String> = emptyList(),
    val showSettingsRational: Boolean = false,
    val navigateToSettings: Boolean = false
)