package com.example.demoproject.presentation.screens.permission.model

data class PermissionModel(
    val permission: String,
    val minSDKVersion: Int = -1,
    val rational: String
)

