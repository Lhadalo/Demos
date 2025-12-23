package com.example.demoproject.presentation.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.demoproject.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoTopBar(
    title: String,
    canNavigateUp: Boolean,
    onNavClick: () -> Unit,
    onLanguageClick: () -> Unit
) {
    Surface(tonalElevation = 4.dp) {
        TopAppBar(
            title = { Text(text = title) },
            actions = {
                IconButton(onClick = onLanguageClick) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.baseline_language_24),
                        contentDescription = stringResource(R.string.content_desc_settings)
                    )
                }
            },
            navigationIcon = {
                Row(
                    modifier = Modifier.fillMaxHeight(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AnimatedVisibility(canNavigateUp) {
                        IconButton(onClick = onNavClick) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.arrow_back),
                                contentDescription = "Go back"
                            )
                        }
                    }
                }
            }
        )
    }
}