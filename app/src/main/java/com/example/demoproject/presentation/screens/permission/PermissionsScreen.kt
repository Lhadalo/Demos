package com.example.demoproject.presentation.screens.permission

import android.Manifest
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.demoproject.R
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
                    rational = stringResource(R.string.rational_access_coarse_location)
                ),
                PermissionModel(
                    permission = Manifest.permission.ACCESS_FINE_LOCATION,
                    rational = stringResource(R.string.rational_access_fine_location)
                ),
                PermissionModel(
                    permission = Manifest.permission.POST_NOTIFICATIONS,
                    rational = stringResource(R.string.rational_access_notifications),
                    minSDKVersion = 33
                )
            ),
        initRequestPermissions = false
    )

    val context = LocalContext.current
    RequestPermissionsHandler(
        manager = manager,
        onPermissionsResult = {
            Toast.makeText(context, "Permissions Granted: $it", Toast.LENGTH_SHORT).show()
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
            Text(stringResource(R.string.all_permissions_are_granted))
        } else {
            Text(stringResource(R.string.info_permissions_not_granted))
            Button(onRequestPermissions, modifier = Modifier.padding(top = 8.dp)) {
                Text(stringResource(R.string.button_request_permissions))
            }
        }
    }
}