package com.example.scary_eye.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.EyeStyle
import com.example.scary_eye.data.model.Language
import com.example.scary_eye.ui.theme.*

/**
 * Settings screen with all app configuration options
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit = {}
) {
    // Settings state (in production, from ViewModel)
    var settings by remember { mutableStateOf(MockDataProvider.defaultSettings) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showEyeStyleDialog by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Background,
                    titleContentColor = OnSurface
                )
            )
        },
        containerColor = Background
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // General Settings
            item {
                SettingsSection(title = "GENERAL") {
                    // Language
                    SettingsClickableItem(
                        title = "Language",
                        subtitle = settings.language.displayName,
                        onClick = { showLanguageDialog = true }
                    )
                    
                    // Dark Mode
                    SettingsSwitchItem(
                        title = "Dark Mode",
                        subtitle = "Use dark theme",
                        checked = settings.isDarkMode,
                        onCheckedChange = { settings = settings.copy(isDarkMode = it) }
                    )
                    
                    // Notifications
                    SettingsSwitchItem(
                        title = "Notifications",
                        subtitle = "Receive quest reminders",
                        checked = settings.notificationsEnabled,
                        onCheckedChange = { settings = settings.copy(notificationsEnabled = it) }
                    )
                }
            }
            
            // Voice Settings
            item {
                SettingsSection(title = "VOICE") {
                    // Voice Output
                    SettingsSwitchItem(
                        title = "Voice Output",
                        subtitle = "Characters speak their responses",
                        checked = settings.voiceOutputEnabled,
                        onCheckedChange = { settings = settings.copy(voiceOutputEnabled = it) }
                    )
                    
                    // Speech Speed
                    SettingsSliderItem(
                        title = "Speech Speed",
                        value = settings.speechSpeed,
                        valueRange = 0.5f..2.0f,
                        onValueChange = { settings = settings.copy(speechSpeed = it) },
                        enabled = settings.voiceOutputEnabled
                    )
                    
                    // Voice Pitch
                    SettingsSliderItem(
                        title = "Voice Pitch",
                        value = settings.voicePitch,
                        valueRange = 0.5f..2.0f,
                        onValueChange = { settings = settings.copy(voicePitch = it) },
                        enabled = settings.voiceOutputEnabled
                    )
                }
            }
            
            // AR Settings
            item {
                SettingsSection(title = "AR SETTINGS") {
                    // Auto-detect Eyes
                    SettingsSwitchItem(
                        title = "Auto-detect Eyes",
                        subtitle = "Automatically place eyes on objects",
                        checked = settings.autoDetectEyes,
                        onCheckedChange = { settings = settings.copy(autoDetectEyes = it) }
                    )
                    
                    // Detection Sensitivity
                    SettingsSliderItem(
                        title = "Detection Sensitivity",
                        value = settings.detectionSensitivity,
                        valueRange = 0.0f..1.0f,
                        onValueChange = { settings = settings.copy(detectionSensitivity = it) }
                    )
                    
                    // Eye Style
                    SettingsClickableItem(
                        title = "Eye Style",
                        subtitle = settings.eyeStyle.name.lowercase().replaceFirstChar { it.uppercase() },
                        onClick = { showEyeStyleDialog = true }
                    )
                }
            }
            
            // About
            item {
                SettingsSection(title = "ABOUT") {
                    SettingsInfoItem(
                        title = "Version",
                        value = "1.0.0"
                    )
                    
                    SettingsClickableItem(
                        title = "Privacy Policy",
                        onClick = { /* Open privacy policy */ }
                    )
                    
                    SettingsClickableItem(
                        title = "Terms of Service",
                        onClick = { /* Open terms */ }
                    )
                    
                    SettingsClickableItem(
                        title = "Licenses",
                        onClick = { /* Open licenses */ }
                    )
                }
            }
        }
    }
    
    // Language selection dialog
    if (showLanguageDialog) {
        LanguageSelectionDialog(
            currentLanguage = settings.language,
            onLanguageSelected = {
                settings = settings.copy(language = it)
                showLanguageDialog = false
            },
            onDismiss = { showLanguageDialog = false }
        )
    }
    
    // Eye style selection dialog
    if (showEyeStyleDialog) {
        EyeStyleSelectionDialog(
            currentStyle = settings.eyeStyle,
            onStyleSelected = {
                settings = settings.copy(eyeStyle = it)
                showEyeStyleDialog = false
            },
            onDismiss = { showEyeStyleDialog = false }
        )
    }
}

/**
 * Settings section container
 */
@Composable
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = Primary,
            modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
        )
        
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Surface
        ) {
            Column(
                modifier = Modifier.padding(vertical = 8.dp),
                content = content
            )
        }
    }
}

/**
 * Settings item with switch
 */
@Composable
private fun SettingsSwitchItem(
    title: String,
    subtitle: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = OnSurface
            )
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = OnSurfaceVariant
                )
            }
        }
        
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = OnPrimary,
                checkedTrackColor = Primary
            )
        )
    }
}

/**
 * Settings item with slider
 */
@Composable
private fun SettingsSliderItem(
    title: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    enabled: Boolean = true
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = if (enabled) OnSurface else OnSurfaceVariant
            )
            Text(
                text = "%.1f".format(value),
                style = MaterialTheme.typography.bodyMedium,
                color = if (enabled) Primary else OnSurfaceVariant
            )
        }
        
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            enabled = enabled,
            colors = SliderDefaults.colors(
                thumbColor = Primary,
                activeTrackColor = Primary
            )
        )
    }
}

/**
 * Settings item that opens another screen/dialog
 */
@Composable
private fun SettingsClickableItem(
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = OnSurface
            )
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = OnSurfaceVariant
                )
            }
        }
        
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = OnSurfaceVariant
        )
    }
}

/**
 * Settings info item (read-only)
 */
@Composable
private fun SettingsInfoItem(
    title: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = OnSurface
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = OnSurfaceVariant
        )
    }
}

/**
 * Language selection dialog
 */
@Composable
private fun LanguageSelectionDialog(
    currentLanguage: Language,
    onLanguageSelected: (Language) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Language") },
        text = {
            Column {
                Language.entries.forEach { language ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onLanguageSelected(language) }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = language == currentLanguage,
                            onClick = { onLanguageSelected(language) }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = language.displayName)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        containerColor = Surface
    )
}

/**
 * Eye style selection dialog
 */
@Composable
private fun EyeStyleSelectionDialog(
    currentStyle: EyeStyle,
    onStyleSelected: (EyeStyle) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Eye Style") },
        text = {
            Column {
                EyeStyle.entries.forEach { style ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onStyleSelected(style) }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = style == currentStyle,
                            onClick = { onStyleSelected(style) }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = style.name.lowercase().replaceFirstChar { it.uppercase() })
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        containerColor = Surface
    )
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    ScaryEyeTheme {
        SettingsScreen()
    }
}
