package com.example.demoproject.presentation.screens.disclosure

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.DemoProjectTheme

/**
 * Item that can show and hide the provided content.
 *
 * @param header the text to display in header
 * @param modifier the [Modifier] to be applied to this layout node
 * @param content the content of the disclosed item
 */
@Composable
fun DisclosureItem(
    header: String,
    modifier: Modifier = Modifier,
    state: DisclosureState = rememberDisclosureState(),
    contentPadding: PaddingValues = PaddingValues(top = 8.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val rotationDegree = animateFloatAsState(if (state.isOpen) 180f else 0f)
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.small)
                .clickable(
                    onClick = { state.toggle() }
                )
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = header,
                fontWeight = FontWeight.W700
            )
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.keyboard_arrow_down),
                contentDescription = "Expand",
                modifier = Modifier.rotate(rotationDegree.value)
            )
        }

        AnimatedVisibility(state.isOpen) {
            Column(modifier = Modifier.padding(contentPadding)) {
                content()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DisclosurePreview() {
    DemoProjectTheme {
        DisclosureItem(
            header = "Expand",
            modifier = Modifier.padding(16.dp),
        ) {
            Text("Eiusmod elit elit minim fugiat ut ad ullamco duis ut laboris et officia sunt eu. Occaecat ad sit elit. Sunt deserunt aliquip fugiat tempor sit occaecat dolore aliqua do esse velit. Excepteur commodo irure nostrud amet labore incididunt sint occaecat elit et reprehenderit incididunt.")
        }
    }
}