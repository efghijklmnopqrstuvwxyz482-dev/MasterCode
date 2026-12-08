package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.domain.model.ReadingFontSize
import com.example.domain.model.UserSettings
import com.example.ui.theme.LocalAcademyColors
import com.example.ui.theme.ThemePreference

@Composable
fun SettingsDialog(
    settings: UserSettings,
    onSelectTheme: (ThemePreference) -> Unit,
    onSelectFontSize: (ReadingFontSize) -> Unit,
    onToggleLineNumbers: (Boolean) -> Unit,
    onToggleAutoExpandCode: (Boolean) -> Unit,
    onToggleInstantQuizFeedback: (Boolean) -> Unit,
    onDismiss: () -> Unit,
) {
    val academyColors = LocalAcademyColors.current

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Learning Preferences",
                style = MaterialTheme.typography.titleLarge,
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = academyColors.successContainer.copy(alpha = 0.4f),
                    border = BorderStroke(1.dp, academyColors.success.copy(alpha = 0.4f)),
                ) {
                    Text(
                        text = "Offline Storage Active • Progress saved via Room & preferences via DataStore",
                        style = MaterialTheme.typography.labelSmall,
                        color = academyColors.success,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Appearance Theme",
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ThemePreference.entries.forEach { pref ->
                            val label = when (pref) {
                                ThemePreference.DARK -> "Dark"
                                ThemePreference.LIGHT -> "Light"
                                ThemePreference.SYSTEM -> "System"
                            }
                            FilterChip(
                                selected = settings.themePreference == pref,
                                onClick = { onSelectTheme(pref) },
                                label = { Text(label) },
                                modifier = Modifier.testTag("settings_theme_${pref.name.lowercase()}"),
                            )
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Lesson Reading Size",
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ReadingFontSize.entries.forEach { size ->
                            FilterChip(
                                selected = settings.readingFontSize == size,
                                onClick = { onSelectFontSize(size) },
                                label = { Text(size.label) },
                                modifier = Modifier.testTag("settings_font_${size.name.lowercase()}"),
                            )
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                SettingsSwitchRow(
                    title = "Code Line Numbers",
                    subtitle = "Display line numbers in Kotlin code examples",
                    checked = settings.showLineNumbersInCode,
                    onCheckedChange = onToggleLineNumbers,
                    testTag = "settings_line_numbers_switch",
                )

                SettingsSwitchRow(
                    title = "Auto-Expand Code Sections",
                    subtitle = "Open source code & output blocks automatically",
                    checked = settings.autoExpandCodeSections,
                    onCheckedChange = onToggleAutoExpandCode,
                    testTag = "settings_auto_expand_switch",
                )

                SettingsSwitchRow(
                    title = "Instant Quiz Feedback",
                    subtitle = "Allow checking explanations after each question",
                    checked = settings.instantQuizFeedback,
                    onCheckedChange = onToggleInstantQuizFeedback,
                    testTag = "settings_instant_feedback_switch",
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("settings_close_button"),
            ) {
                Text("Done")
            }
        },
    )
}

@Composable
private fun SettingsSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(text = title, style = MaterialTheme.typography.titleSmall)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag),
        )
    }
}
