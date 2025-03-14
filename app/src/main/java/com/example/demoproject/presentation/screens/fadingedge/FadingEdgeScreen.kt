package com.example.demoproject.presentation.screens.fadingedge

import android.widget.Toast
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoproject.presentation.screens.swipedismiss.model.Email
import com.example.demoproject.presentation.theme.spacing

@Composable
fun FadingEdgeScreen() {
    val context = LocalContext.current
    val state = rememberLazyListState()
    val emails = remember {
        val sampleEmails = Email.getSampleEmails(context)
        mutableStateListOf(*sampleEmails)
    }
    Column(verticalArrangement = Arrangement.Center) {
        LazyColumn(
            state = state,
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small),
            contentPadding = PaddingValues(vertical = MaterialTheme.spacing.default),
            modifier = Modifier
                .fillMaxWidth()
                .topFadingEdge(
                    color = MaterialTheme.colorScheme.background,
                    width = 64.dp,
                    spec = tween(500),
                    isVisible = state.canScrollBackward
                )
                .bottomFadingEdge(
                    color = MaterialTheme.colorScheme.background,
                    width = 72.dp,
                    spec = tween(500),
                    isVisible = state.canScrollForward
                )
        ) {
            items(emails, key = { it.id }) { email ->
                ListItem(email.subject, email.text)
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
