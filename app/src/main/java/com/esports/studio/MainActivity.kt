package com.esports.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import com.esports.studio.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EsportsStudioTheme {
                StudioMainScreen()
            }
        }
    }
}

@Composable
fun StudioMainScreen() {
    var isLive by remember { mutableStateOf(false) }
    var streamKey by remember { mutableStateOf("") }
    
    val checklistItems = remember {
        listOf(
            "Audio Input (Mic) - Active" to true,
            "Camera Input - Detected" to true,
            "Network Stability - High" to true,
            "Stream Settings - Optimized" to true,
            "Go-Live Key - Loaded" to (streamKey.isNotEmpty())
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
                color = if (isLive) Color(0xFF10B981) else Color(0xFFEF4444),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isLive) "LIVE" else "Not Live",
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Stream Metrics",
            color = TextWhite.copy(alpha = 0.7f),
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(CardSurface)
                .border(1.dp, BorderBlue, RoundedCornerShape(16.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            MetricItem("Aspect", "16:9")
            MetricItem("Resolution", "720p60")
            MetricItem("Bitrate", "6000 kbps")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Preparation Checklist",
            color = TextWhite.copy(alpha = 0.7f),
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(CardSurface)
                .border(1.dp, BorderBlue, RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            checklistItems.forEach { (text, checked) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = text, color = TextWhite)
                    Switch(
                        checked = checked,
                        onCheckedChange = { },
                        enabled = false,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = AccentBlue
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = streamKey,
            onValueChange = { streamKey = it },
            label = { Text("Go-Live Key", color = TextWhite.copy(alpha = 0.5f)) },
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

        Button(
            onClick = { isLive = !isLive },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AccentBlue,
                contentColor = DeepNavy
            )
        ) {
            Text(
                text = if (isLive) "Stop Stream" else "Go Live",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun MetricItem(label: String, value: String) {
    Column {
        Text(text = label, color = TextWhite.copy(alpha = 0.5f), fontSize = 12.sp)
        Text(text = value, color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}
