package com.example.demoproject.presentation.screens.permission.presentation

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.demoproject.presentation.screens.permission.manager.RequestPermissionsManager
import com.example.demoproject.presentation.screens.permission.manager.openAppSetting
import com.example.demoproject.presentation.theme.spacing

@Composable
fun RequestPermissionsHandler(
    manager: RequestPermissionsManager,
    onPermissionsResult: (Boolean) -> Unit = {}
) {
    val state = manager.state

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = {
            val result = manager.onPermissionResult(it)
            onPermissionsResult(result)
        }
    )

    val lifecycleOwner = LocalLifecycleOwner.current
    val lifecycleState by lifecycleOwner.lifecycle.currentStateFlow.collectAsState()
    LaunchedEffect(lifecycleState) {
        if (lifecycleState.isAtLeast(Lifecycle.State.STARTED)) {
            manager.checkPermissions()
        }
    }

    LaunchedEffect(state.requestPermissions) {
        if (!manager.permissionsGranted && state.requestPermissions) {
            permissionLauncher.launch(state.permissions.toTypedArray())
        }
    }

    val activity = LocalActivity.current
    LaunchedEffect(state.navigateToSettings) {
        if (state.navigateToSettings) {
            activity?.openAppSetting()
            manager.onSystemSettingsWasOpened()
        }
    }

    if (state.showRetryRational) {
        RationaleDialog(
            rationals = state.rationals,
            onRetry = manager::requestPermissions
        )
    }

    if (state.showSettingsRational) {
        Dialog(onDismissRequest = {}) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Access Denied",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.height(MaterialTheme.spacing.small))

                    Text(
                        text = "In order to use this app you need to accept the permissions. Click the button to open Setting and accept the permission there.",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    TextButton(
                        onClick = manager::openSystemSettings,
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Open Settings")
                    }
                }
            }
        }
    }
}