package com.example.demoproject.presentation.screens.expandcollapse

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.spacing

@Composable
fun ExpandCollapseScreen() {
    var isExpanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(MaterialTheme.spacing.default)) {
        Header(
            isExpanded = isExpanded,
            onHeaderClicked = { isExpanded = !isExpanded }
        )

        AnimatedVisibility(visible = isExpanded) {
            Content()
        }
    }
}

@Composable
private fun Header(
    isExpanded: Boolean,
    onHeaderClicked: () -> Unit
) {
    val rotationDegreeAnim by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "Rotation Degree"
    )
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable { onHeaderClicked() }
            .padding(vertical = MaterialTheme.spacing.small)
    ) {
        Text(
            text =
                if (isExpanded) stringResource(R.string.common_collapse)
                else stringResource(R.string.common_expand),
            style = MaterialTheme.typography.titleMedium
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = stringResource(R.string.common_arrow),
            modifier = Modifier.rotate(rotationDegreeAnim)
        )
    }
}

@Composable
private fun Content() {
    Text(text = stringResource(id = R.string.lorem_ipsum))
}

@Preview(showBackground = true)
@Composable
private fun ExpandCollapseScreenPreview() {
    ExpandCollapseScreen()
}