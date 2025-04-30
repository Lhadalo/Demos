package com.example.demoproject.presentation.screens.permission

import android.Manifest
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.permission.manager.rememberPermissionsManager
import com.example.demoproject.presentation.screens.permission.model.PermissionModel
import com.example.demoproject.presentation.screens.permission.presentation.RequestPermissionsHandler

@Composable
fun PermissionsScreen() {
    val manager = rememberPermissionsManager(
        permissions =
            listOf(
                PermissionModel(
                    permission = Manifest.permission.ACCESS_COARSE_LOCATION,
                    rational = "Access to coarse location is needed"
                ),
                PermissionModel(
                    permission = Manifest.permission.ACCESS_FINE_LOCATION,
                    rational = "Access to fine location is needed"
                ),
                PermissionModel(
                    permission = Manifest.permission.POST_NOTIFICATIONS,
                    rational = "Access to notifications is needed",
                    minSDKVersion = 33
                )
            ),
        initRequestPermissions = false
    )

    RequestPermissionsHandler(
        manager = manager,
        onPermissionsGranted = {

        }
    )

    PermissionsScreenContent(
        permissionsGranted = manager.permissionsGranted,
        onRequestPermissions = {
            manager.requestPermissions()
        }
    )
}

@Composable
private fun PermissionsScreenContent(
    permissionsGranted: Boolean,
    onRequestPermissions: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (permissionsGranted) {
            Text("All permissions are granted")
        } else {
            Text("Permissions are not granted. Tap the button to request them.")
            Button(onRequestPermissions, modifier = Modifier.padding(top = 8.dp)) {
                Text("Request the permissions")
            }
        }
    }
}