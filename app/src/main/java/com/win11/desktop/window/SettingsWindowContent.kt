package com.win11.desktop.window

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.win11.desktop.SettingsCategory
import com.win11.desktop.components.settings.*
import com.win11.desktop.data.EmulatorSettings

@Composable
fun SettingsWindowContent(emulatorSettings: EmulatorSettings) {
    val colorScheme = MaterialTheme.colorScheme
    val accent = colorScheme.primary
    var selectedCategory by remember { mutableStateOf(SettingsCategory.DISPLAY) }

    Row(modifier = Modifier.fillMaxSize().background(colorScheme.background)) {
        Column(
            modifier = Modifier
                .width(200.dp)
                .fillMaxHeight()
                .background(colorScheme.surface)
                .padding(vertical = 8.dp)
        ) {
            SettingsCategory.entries.forEach { category ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { selectedCategory = category }
                        )
                        .background(
                            if (category == selectedCategory) accent.copy(alpha = 0.08f) else androidx.compose.ui.graphics.Color.Transparent,
                            RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        category.icon,
                        contentDescription = category.label,
                        tint = if (category == selectedCategory) accent else colorScheme.onSurface.copy(alpha = 0.5f),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        category.label,
                        fontSize = 12.sp,
                        fontWeight = if (category == selectedCategory) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (category == selectedCategory) accent else colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(16.dp)
        ) {
            Text(
                selectedCategory.label,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            when (selectedCategory) {
                SettingsCategory.DISPLAY -> DisplaySettingsPanel(emulatorSettings)
                SettingsCategory.PERSONALIZATION -> PersonalizationSettingsPanel(emulatorSettings)
                SettingsCategory.STORAGE -> StorageSettingsPanel(emulatorSettings)
                SettingsCategory.NETWORK -> NetworkSettingsPanel(emulatorSettings)
                SettingsCategory.AUDIO -> AudioSettingsPanel(emulatorSettings)
                SettingsCategory.SYSTEM -> SystemSettingsPanel(emulatorSettings)
                SettingsCategory.ABOUT -> AboutSettingsPanel(emulatorSettings)
            }
        }
    }
}
