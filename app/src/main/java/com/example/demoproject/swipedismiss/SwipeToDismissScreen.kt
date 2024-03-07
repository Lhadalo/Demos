package com.example.demoproject.swipedismiss

import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoproject.swipedismiss.components.DefaultConfig
import com.example.demoproject.swipedismiss.components.SwipeConfig
import com.example.demoproject.swipedismiss.components.SwipeableItem
import com.example.demoproject.swipedismiss.model.Email

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun SwipeToDismissScreen() {
    val emails = remember { mutableStateListOf(*Email.sampleEmails) }

    LazyColumn {
        items(emails, key = { it.id }) { email ->
            SwipeableItem(
                defaultConfig = DefaultConfig(
                    backgroundColor = MaterialTheme.colorScheme.background,
                    iconAnimationSpec = tween()
                ),
                swipeToStartConfig = SwipeConfig(
                    iconVector = Icons.Default.Delete,
                    backgroundColor = MaterialTheme.colorScheme.error,
                    iconTint = Color.White.copy(alpha = .9f),
                    onAction = { emails.remove(email) }
                ),
                swipeToEndConfig = SwipeConfig(
                    iconVector = Icons.Default.Done,
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    iconTint = Color.White,
                    removeItem = false,
                    onAction = {
                        val newEmail = email.copy(subject = "Changed")
                        val index = emails.indexOfFirst { it.id == newEmail.id }
                        emails[index] = newEmail
                    }
                ),
                modifier = Modifier.animateItemPlacement()
            ) {
                ListItem(title = email.subject, subtitle = email.text)
            }
        }
    }
}

@Composable
private fun ListItem(title: String, subtitle: String) {
    Card(
        shape = RectangleShape,
        elevation = CardDefaults.cardElevation(1.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.alpha(.64f)
                )
            }
            Text(
                text = "5:00",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.alpha(.56f),
                fontSize = 12.sp
            )
        }
    }
}