package com.example.demoproject.presentation.components.languagebottomsheet

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import com.example.demoproject.R
import com.example.demoproject.presentation.screens.animatedbottomsheet.AnimatedBottomSheet
import com.example.demoproject.presentation.theme.DemoProjectTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageBottomSheet(
    isOpen: Boolean,
    onDismissRequest: () -> Unit
) {
    val state = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    AnimatedBottomSheet(
        sheetState = state,
        isVisible = isOpen,
        onDismissRequest = onDismissRequest
    ) {
        LanguageBottomSheetContent(
            onLanguageSelected = { language ->
                scope.launch {
                    state.hide()
                    onDismissRequest()
                    val locale = LocaleListCompat.forLanguageTags(language.tag)
                    AppCompatDelegate.setApplicationLocales(locale)
                }
            },
            onSystemSettingsClick = {
                openLanguageSettings(context)
                onDismissRequest()
            }
        )
    }
}

@Composable
private fun LanguageBottomSheetContent(
    onLanguageSelected: (Language) -> Unit,
    onSystemSettingsClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        LanguageItem(
            icon = ImageVector.vectorResource(Language.SWEDISH.iconResId),
            label = Language.SWEDISH.label,
            onClick = { onLanguageSelected(Language.SWEDISH) }
        )
        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
        LanguageItem(
            icon = ImageVector.vectorResource(Language.ENGLISH.iconResId),
            label = Language.ENGLISH.label,
            onClick = { onLanguageSelected(Language.ENGLISH) }
        )
        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
        SettingsItem(
            icon = ImageVector.vectorResource(R.drawable.baseline_language_24),
            label = stringResource(R.string.system_settings),
            onClick = { onSystemSettingsClick() }
        )
    }
}

@Composable
private fun LanguageItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .height(72.dp)
            .padding(horizontal = 16.dp)
    ) {
        Image(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(4.dp))
                .clip(RoundedCornerShape(4.dp))
                .size(32.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall
        )
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .height(72.dp)
            .padding(horizontal = 16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.onSecondary,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(4.dp))
                .clip(RoundedCornerShape(4.dp))
                .size(32.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall
        )
    }
}

private fun openLanguageSettings(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val languageSettingsIntent = Intent(
            Settings.ACTION_APP_LOCALE_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        )
        context.startActivity(languageSettingsIntent)
    } else {
        Toast.makeText(context, "Meh", Toast.LENGTH_SHORT).show()
    }
}

@Preview(showBackground = true)
@Composable
private fun LanguageBottomSheetPreview() {
    DemoProjectTheme {
        LanguageBottomSheet(isOpen = true) { }
//        LanguageBottomSheetContent(onLanguageSelected = {}, onSystemSettingsClick = {})
    }
}




