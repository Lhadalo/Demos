package com.example.demoproject.presentation.screens.swipedismiss

import android.widget.Toast
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoproject.R
import com.example.demoproject.presentation.screens.swipedismiss.components.DefaultConfig
import com.example.demoproject.presentation.screens.swipedismiss.components.SwipeConfig
import com.example.demoproject.presentation.screens.swipedismiss.components.SwipeableItem
import com.example.demoproject.presentation.screens.swipedismiss.model.Email
import com.example.demoproject.presentation.theme.spacing

@Composable
fun SwipeToDismissScreen() {
    val context = LocalContext.current
    val emails = remember { mutableStateListOf(*Email.getSampleEmails(context)) }

    LazyColumn {
        items(emails, key = { it.id }) { email ->
            SwipeableItem(
                defaultConfig = DefaultConfig(
                    backgroundColor = Color.LightGray,
                    iconTint = MaterialTheme.colorScheme.onSurface,
                    triggerThreshold = 100.dp
                ),
                swipeToStartConfig = SwipeConfig(
                    iconVector = ImageVector.vectorResource(R.drawable.delete),
                    backgroundColor = MaterialTheme.colorScheme.error,
                    iconTint = MaterialTheme.colorScheme.onError,
                    onAction = { emails.remove(email) }
                ),
                swipeToEndConfig = SwipeConfig(
                    iconVector = ImageVector.vectorResource(R.drawable.done_outline),
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    iconTint = MaterialTheme.colorScheme.onPrimary,
                    removeItem = false,
                    onAction = {
                        val newEmail = email.copy(subject = "Changed")
                        val index = emails.indexOfFirst { it.id == newEmail.id }
                        emails[index] = newEmail
                    }
                ),
                modifier = Modifier.animateItem()
            ) {
                ListItem(title = email.subject, subtitle = email.text)
            }
        }
    }
}

@Composable
private fun ListItem(title: String, subtitle: String) {
    val context = LocalContext.current
    Card(
        shape = RectangleShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.clickable {
            Toast.makeText(context, title, Toast.LENGTH_SHORT).show()
        }
    ) {
        Row(
            modifier = Modifier
                .padding(MaterialTheme.spacing.default)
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