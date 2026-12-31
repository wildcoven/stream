package com.esports.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.esports.studio.ui.theme.AccentBlue
import com.esports.studio.ui.theme.BorderBlue
import com.esports.studio.ui.theme.CardSurface
import com.esports.studio.ui.theme.DeepNavy
import com.esports.studio.ui.theme.TextWhite
import com.esports.studio.ui.theme.EsportsStudioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EsportsStudioTheme {
                val streamManager = remember { StreamManager() }
                StudioMainScreen(streamManager)
            }
        }
    }
}

@Composable
fun StudioMainScreen(streamManager: StreamManager) {
    val isLive by streamManager.isLive.collectAsState()
    val streamKey by streamManager.streamKey.collectAsState()

    val checklistItems = remember {
        listOf(
            "Audio Input (Mic) - Active" to true,
            "Camera Input - Detected" to true,
            "Network Stability - High" to true,
            "Stream Settings - Optimized" to true,
            "Go-Live Key - Loaded" to streamKey.isNotEmpty()
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepNavy)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "eSports Studio",
                color = TextWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Surface(
                color = if (isLive) Color(0xFFFF4757) else AccentBlue,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = if (isLive) "LIVE" else "NOT ON AIR",
                    color = TextWhite,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Stream Metrics",
            color = TextWhite,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MetricItem(label = "Bitrate", value = if (isLive) "6000 kbps" else "0 kbps")
            MetricItem(label = "FPS", value = if (isLive) "60" else "-")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Preparation Checklist",
            color = TextWhite,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            checklistItems.forEach { (text, checked) ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = text,
                        color = if (checked) TextWhite else Color.Gray
                    )
                    Switch(
                        checked = checked,
                        onCheckedChange = {},
                        enabled = false
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = streamKey,
            onValueChange = { streamManager.setStreamKey(it) },
            label = { Text("Go-Live Key") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AccentBlue,
                unfocusedBorderColor = BorderBlue,
                focusedTextColor = TextWhite,
                unfocusedTextColor = TextWhite
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (isLive) Color(0xFF2F3640) else AccentBlue),
            onClick = {
                if (isLive) {
                    streamManager.stopStream()
                } else {
                    streamManager.startStream()
                }
            }
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = if (isLive) "Stop Stream" else "Go Live",
                    color = TextWhite,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun MetricItem(label: String, value: String) {
    Column {
        Text(text = label, color = TextWhite)
        Text(text = value, color = TextWhite)
    }
}
