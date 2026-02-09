package com.example.demoproject.presentation.screens.swipedismiss

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import com.example.demoproject.R
import com.example.demoproject.presentation.components.ListItem
import com.example.demoproject.presentation.screens.swipedismiss.components.DefaultConfig
import com.example.demoproject.presentation.screens.swipedismiss.components.SwipeConfig
import com.example.demoproject.presentation.screens.swipedismiss.components.SwipeableItem
import com.example.demoproject.presentation.screens.swipedismiss.model.Email

@Composable
fun SwipeToDismissScreen() {
    val context = LocalContext.current
    val emails = remember { mutableStateListOf(*Email.getSampleEmails(context)) }

    LazyColumn {
        items(emails, key = { it.id }) { email ->
            SwipeableItem(
                defaultConfig = DefaultConfig(
                    backgroundColor = Color.LightGray,
                    iconTint = MaterialTheme.colorScheme.onSurface
                ),
                swipeToStartConfig = SwipeConfig(
                    iconVector = ImageVector.vectorResource(R.drawable.delete),
                    backgroundColor = MaterialTheme.colorScheme.error,
                    iconTint = MaterialTheme.colorScheme.onError
                ),
                swipeToEndConfig = SwipeConfig(
                    iconVector = ImageVector.vectorResource(R.drawable.done_outline),
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    iconTint = MaterialTheme.colorScheme.onPrimary
                ),
                onActionEndToStart = {
                    emails.remove(email)
                },
                onActionStartToEnd = {
                    emails.remove(email)
                },
                modifier = Modifier.animateItem()
            ) {
                ListItem(title = email.subject, subtitle = email.text)
            }
        }
    }
}