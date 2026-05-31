package com.win11.desktop.window

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.win11.desktop.components.*
import java.io.File

@Composable
fun ThisPcContent() {
    val colorScheme = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("此电脑", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = colorScheme.onBackground)
        Spacer(modifier = Modifier.height(16.dp))
        Text("设备和驱动器", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = colorScheme.onBackground.copy(alpha = 0.6f))
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DriveCard("C:", "本地磁盘", "48.2 GB / 128 GB", 0.38f)
            DriveCard("D:", "数据盘", "156 GB / 512 GB", 0.30f)
            DriveCard("E:", "扩展盘", "89.5 GB / 256 GB", 0.35f)
        }
    }
}

@Composable
fun DriveCard(letter: String, name: String, usage: String, progress: Float) {
    val colorScheme = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.width(160.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("$letter $name", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = colorScheme.onSurface)
            Spacer(modifier = Modifier.height(4.dp))
            Text(usage, fontSize = 11.sp, color = colorScheme.onSurface.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(4.dp),
                color = colorScheme.primary,
                trackColor = colorScheme.onSurface.copy(alpha = 0.1f),
            )
        }
    }
}

@Composable
fun RecycleBinContent() {
    val colorScheme = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(40.dp))
        RecycleBinIcon(modifier = Modifier.size(64.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("回收站为空", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = colorScheme.onBackground)
        Spacer(modifier = Modifier.height(8.dp))
        Text("已删除的文件将显示在此处", fontSize = 13.sp, color = colorScheme.onBackground.copy(alpha = 0.5f))
    }
}

@Composable
fun XigeContent() {
    val colorScheme = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(30.dp))
        XigeIcon(modifier = Modifier.size(72.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("xige", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = colorScheme.primary)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Xi桌面专属应用", fontSize = 14.sp, color = colorScheme.onBackground.copy(alpha = 0.6f))
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("应用信息", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = colorScheme.onSurface)
                Spacer(modifier = Modifier.height(8.dp))
                Text("版本: 1.0.0", fontSize = 13.sp, color = colorScheme.onSurface.copy(alpha = 0.7f))
                Text("开发者: Xi Studio", fontSize = 13.sp, color = colorScheme.onSurface.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
fun XiMusicContent() {
    val colorScheme = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("xi音乐", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = colorScheme.onBackground)
        Spacer(modifier = Modifier.height(16.dp))
        val songs = listOf("晴天 - 周杰伦" to "4:29", "七里香 - 周杰伦" to "4:59", "稻香 - 周杰伦" to "3:43", "夜曲 - 周杰伦" to "3:46", "青花瓷 - 周杰伦" to "3:59")
        songs.forEach { (name, duration) ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    XiMusicIcon(modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(name, fontSize = 13.sp, color = colorScheme.onBackground)
                }
                Text(duration, fontSize = 12.sp, color = colorScheme.onBackground.copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
fun XiOfficeContent() {
    val colorScheme = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("xi office", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = colorScheme.onBackground)
        Spacer(modifier = Modifier.height(16.dp))
        Text("最近文档", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = colorScheme.onBackground.copy(alpha = 0.6f))
        Spacer(modifier = Modifier.height(8.dp))
        val docs = listOf("工作计划.docx" to "今天", "季度报告.xlsx" to "昨天", "演示文稿.pptx" to "3天前", "会议记录.docx" to "上周")
        docs.forEach { (name, time) ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    XiOfficeIcon(modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(name, fontSize = 13.sp, color = colorScheme.onBackground)
                }
                Text(time, fontSize = 12.sp, color = colorScheme.onBackground.copy(alpha = 0.5f))
            }
        }
    }
}
