package com.win11.desktop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.win11.desktop.components.settings.*
import com.win11.desktop.data.EmulatorSettings
import com.win11.desktop.ui.theme.*

enum class SettingsCategory(val label: String, val icon: ImageVector) {
    DISPLAY("显示与界面", Icons.Outlined.DesktopWindows),
    PERSONALIZATION("个性化与主题", Icons.Outlined.Palette),
    STORAGE("存储与共享", Icons.Outlined.FolderOpen),
    NETWORK("网络与定位", Icons.Outlined.Wifi),
    AUDIO("声音与麦克风", Icons.Outlined.VolumeUp),
    SYSTEM("系统设置", Icons.Outlined.Settings),
    ABOUT("关于与更新", Icons.Outlined.Info)
}

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            val emulatorSettings = remember { EmulatorSettings(this) }
            val themeMode by emulatorSettings.themeMode.collectAsState(initial = 0)
            val accentColor by emulatorSettings.accentColor.collectAsState(initial = 0)
            val darkTheme = when (themeMode) {
                1 -> false
                2 -> true
                else -> isSystemInDarkTheme()
            }
            Win11DesktopTheme(darkTheme = darkTheme, accentColorIndex = accentColor) {
                SettingsMainScreen(onBack = { finish() }, emulatorSettings = emulatorSettings)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsMainScreen(onBack: () -> Unit, emulatorSettings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val colorScheme = MaterialTheme.colorScheme
    val accent = colorScheme.primary

    var selectedCategory by remember { mutableStateOf(SettingsCategory.DISPLAY) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("设置", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("返回", color = accent) }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colorScheme.surface)
            )
        }
    ) { padding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .width(260.dp)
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
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            category.icon,
                            contentDescription = category.label,
                            tint = if (category == selectedCategory) accent else colorScheme.onSurface.copy(alpha = 0.5f),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            category.label,
                            fontSize = 13.sp,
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
                    .padding(24.dp)
            ) {
                Text(
                    selectedCategory.label,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 16.dp)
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
}
