package com.win11.desktop.components.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingSectionHeader(title: String) {
    val accent = MaterialTheme.colorScheme.primary
    Text(
        text = title,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = accent,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}

@Composable
fun SettingSwitchRow(
    label: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    enabled: Boolean = true
) {
    val accent = MaterialTheme.colorScheme.primary
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val descColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
    val disabledCardColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (enabled) cardColor else disabledCardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = if (enabled) labelColor else Color.Gray)
                if (description.isNotEmpty()) {
                    Text(description, fontSize = 12.sp, color = descColor, modifier = Modifier.padding(top = 2.dp))
                }
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                enabled = enabled,
                colors = SwitchDefaults.colors(checkedTrackColor = accent)
            )
        }
    }
}

@Composable
fun SettingSliderRow(
    label: String,
    description: String,
    value: Int,
    onValueChange: (Int) -> Unit,
    valueRange: IntRange,
    step: Int = 1,
    valueSuffix: String = "",
    enabled: Boolean = true
) {
    val accent = MaterialTheme.colorScheme.primary
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val descColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
    val disabledCardColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (enabled) cardColor else disabledCardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = if (enabled) labelColor else Color.Gray)
                    if (description.isNotEmpty()) {
                        Text(description, fontSize = 12.sp, color = descColor, modifier = Modifier.padding(top = 2.dp))
                    }
                }
                Text(
                    "$value$valueSuffix",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = accent,
                    modifier = Modifier.padding(start = 12.dp)
                )
            }
            Slider(
                value = value.toFloat(),
                onValueChange = { onValueChange(it.toInt()) },
                valueRange = valueRange.first.toFloat()..valueRange.last.toFloat(),
                steps = if (step > 0) ((valueRange.last - valueRange.first) / step - 1).coerceAtLeast(0) else 0,
                enabled = enabled,
                colors = SliderDefaults.colors(activeTrackColor = accent),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun SettingDropdownRow(
    label: String,
    description: String,
    options: List<String>,
    selectedIndex: Int,
    onSelectionChange: (Int) -> Unit,
    enabled: Boolean = true
) {
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val descColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
    val disabledCardColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)

    var expanded = remember { androidx.compose.runtime.mutableStateOf(false) }
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (enabled) cardColor else disabledCardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = if (enabled) labelColor else Color.Gray)
                if (description.isNotEmpty()) {
                    Text(description, fontSize = 12.sp, color = descColor, modifier = Modifier.padding(top = 2.dp))
                }
            }
            Box {
                OutlinedButton(
                    onClick = { if (enabled) expanded.value = true },
                    shape = RoundedCornerShape(6.dp),
                    enabled = enabled,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = labelColor)
                ) {
                    Text(options.getOrElse(selectedIndex) { options.firstOrNull() ?: "" }, fontSize = 13.sp)
                }
                DropdownMenu(
                    expanded = expanded.value,
                    onDismissRequest = { expanded.value = false }
                ) {
                    options.forEachIndexed { index, option ->
                        DropdownMenuItem(
                            text = { Text(option, fontSize = 13.sp) },
                            onClick = {
                                onSelectionChange(index)
                                expanded.value = false
                            },
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingTextInputRow(
    label: String,
    description: String,
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean = true,
    placeholder: String = ""
) {
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val descColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
    val disabledCardColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (enabled) cardColor else disabledCardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = if (enabled) labelColor else Color.Gray)
                if (description.isNotEmpty()) {
                    Text(description, fontSize = 12.sp, color = descColor, modifier = Modifier.padding(top = 2.dp))
                }
            }
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                placeholder = if (placeholder.isNotEmpty()) {{ Text(placeholder, fontSize = 13.sp, color = Color.Gray) }} else null,
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = labelColor),
                modifier = Modifier.width(180.dp),
                shape = RoundedCornerShape(6.dp)
            )
        }
    }
}

@Composable
fun SettingButtonRow(
    label: String,
    description: String,
    buttonText: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    isDestructive: Boolean = false
) {
    val accent = MaterialTheme.colorScheme.primary
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val descColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = cardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = if (enabled) labelColor else Color.Gray)
                if (description.isNotEmpty()) {
                    Text(description, fontSize = 12.sp, color = descColor, modifier = Modifier.padding(top = 2.dp))
                }
            }
            Button(
                onClick = onClick,
                enabled = enabled,
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDestructive) Color(0xFFC42B1C) else accent
                )
            ) {
                Text(buttonText, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun SettingReadOnlyRow(
    label: String,
    description: String,
    value: String
) {
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val descColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = cardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = labelColor)
                if (description.isNotEmpty()) {
                    Text(description, fontSize = 12.sp, color = descColor, modifier = Modifier.padding(top = 2.dp))
                }
            }
            Text(value, fontSize = 13.sp, color = descColor)
        }
    }
}

@Composable
fun SettingShortcutRow(
    label: String,
    currentKey: String,
    onReset: () -> Unit
) {
    val accent = MaterialTheme.colorScheme.primary
    val cardColor = MaterialTheme.colorScheme.surface
    val labelColor = MaterialTheme.colorScheme.onSurface
    val borderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
    val keyBgColor = MaterialTheme.colorScheme.surfaceVariant

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = cardColor,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = labelColor, modifier = Modifier.weight(1f))
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = keyBgColor,
                border = androidx.compose.foundation.BorderStroke(1.dp, borderColor)
            ) {
                Text(
                    currentKey,
                    fontSize = 12.sp,
                    color = labelColor,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            TextButton(onClick = onReset) {
                Text("重置", fontSize = 12.sp, color = accent)
            }
        }
    }
}
