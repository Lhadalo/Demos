package com.example.demoproject.presentation.screens.permission.manager

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.demoproject.presentation.screens.permission.model.PermissionModel

class RequestPermissionsManager(
    private var context: Context?,
    private val permissions: List<PermissionModel>,
    initRequestPermissions: Boolean
) {
    private var startPermissionRequest = 0L
    private var endPermissionRequest = 0L
    private val neededPermissions = permissions
        .filter { it.minSDKVersion <= Build.VERSION.SDK_INT }
        .map { it.permission }

    var state by mutableStateOf(
        RequestPermissionsState(
            permissions = neededPermissions,
            requestPermissions = initRequestPermissions
        )
    )
        private set

    var permissionsGranted by mutableStateOf(false)
        private set

    fun onPermissionResult(result: Map<String, Boolean>) {
        state = state.copy(requestPermissions = false)
        endPermissionRequest = System.currentTimeMillis()

        val notGrantedPermissions =
            permissions.filter { it.permission in result.filter { permission -> permission.value.not() } }

        if (notGrantedPermissions.isNotEmpty()) {
            // All permissions was not granted, we should show rationale
            state = state.copy(permissions = notGrantedPermissions.map { it.permission })
            state = if ((endPermissionRequest - startPermissionRequest) < 200) {
                // If we get result back immediately it means we can't request permissions anymore
                // In this case we have to open the app settings
                state.copy(showSettingsRational = true)
            } else {
                // Otherwise we can try to request the permission again.
                state.copy(
                    showRetryRational = notGrantedPermissions.isNotEmpty(),
                    rationals = notGrantedPermissions.map { it.rational }
                )
            }
        } else {
            // All permissions was granted
            permissionsGranted = true
            Log.d("PermissionsManager", "All permissions granted")
        }
    }

    fun checkPermissions() {
        val permissionsGranted = neededPermissions.all { context?.permissionGranted(it) == true }
        Log.d("PermissionsManager", "Permissions are granted: $permissionsGranted")
        this.permissionsGranted = permissionsGranted
    }

    fun requestPermissions() {
        state = state.copy(
            requestPermissions = true,
            showRetryRational = false
        )
        startPermissionRequest = System.currentTimeMillis()
    }

    fun openSystemSettings() {
        state = state.copy(
            navigateToSettings = true
        )
    }

    fun onSystemSettingsWasOpened() {
        state = state.copy(
            requestPermissions = false,
            navigateToSettings = false,
            showSettingsRational = false
        )
    }

    fun onDispose() {
        context = null
    }
}

@Composable
fun rememberPermissionsManager(
    permissions: List<PermissionModel>,
    initRequestPermissions: Boolean = true
): RequestPermissionsManager {
    val context = LocalContext.current
    val manager =
        remember { RequestPermissionsManager(context, permissions, initRequestPermissions) }

    DisposableEffect(Unit) {
        onDispose {
            manager.onDispose()
        }
    }

    return manager
}