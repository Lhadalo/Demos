package com.example.demoproject.presentation.tutorial

import android.graphics.pdf.models.ListItem
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.demoproject.R

@Composable
fun ListScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        ListItem()
        ListItem()
    }
}

@Composable
fun ListItem() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Box(modifier = Modifier.size(72.dp)) {
            Image(
                painter = painterResource(R.drawable.beacon),
                contentDescription = null
            )
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.baseline_language_24),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.fillMaxSize()
            )
        }
        Column(modifier = Modifier.padding(start = 8.dp)) {
            Text(text = "Title", style = MaterialTheme.typography.titleMedium)
            Text(text = "Subtitle", style = MaterialTheme.typography.bodyMedium)
        }
    }
}