package com.example.demoproject.presentation.screens.permission

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import com.example.demoproject.presentation.screens.permission.model.PermissionModel

fun Context.isPermissionsGranted(permissions: List<PermissionModel>): Boolean {
    val neededPermissions = permissions
        .filter { it.minSDKVersion <= Build.VERSION.SDK_INT }
        .map { it.permission }
        .toTypedArray()

    for (permission in neededPermissions) {
        if (!permissionGranted(permission)) {
            return false
        }
    }

    return true
}

fun Context.permissionGranted(permission: String): Boolean {
    return ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED
}

fun Activity.openAppSetting() {
    Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", packageName, null)
    ).also(::startActivity)
}