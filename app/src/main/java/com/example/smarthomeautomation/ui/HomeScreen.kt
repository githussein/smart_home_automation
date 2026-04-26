package com.example.smarthomeautomation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Vibrant Light Palette
val BackgroundColor = Color(0xFFF3F4F6) // Light Gray
val TextPrimary = Color(0xFF1F2937)     // Dark Gray
val TextSecondary = Color(0xFF6B7280)   // Medium Gray
val TextWhite = Color(0xFFFFFFFF)

val VibrantOrange = Color(0xFFFF9F43)
val VibrantPurple = Color(0xFF9B59B6)
val VibrantGreen = Color(0xFF2ECC71)
val VibrantCyan = Color(0xFF00D2D3)
val VibrantPink = Color(0xFFFF9FF3)
val VibrantRed = Color(0xFFFF6B6B)
val CardWhite = Color(0xFFFFFFFF)

@Preview
@Composable
fun HomeScreen() {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(horizontal = 24.dp, vertical = 40.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            HeaderSection(isConnected = true)
            SensorsDashboard()
            SwitchControlsSection()
            AlarmControlCard()
        }
    }
}

@Composable
fun HeaderSection(isConnected: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Welcome Home", color = TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
            Text("Ready for today?", color = TextSecondary, fontSize = 16.sp)
        }
        
        // Status Pill
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(CardWhite)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(if (isConnected) VibrantGreen else VibrantRed)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (isConnected) "Online" else "Offline", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun SensorsDashboard() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Environment", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Temperature Card - Vibrant Orange Solid
            Card(
                modifier = Modifier.weight(1f).height(140.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = VibrantOrange)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp).fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(TextWhite.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Info, contentDescription = null, tint = TextWhite, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Climate", color = TextWhite.copy(alpha = 0.9f), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Text("28°C", color = TextWhite, fontSize = 36.sp, fontWeight = FontWeight.Black)
                }
            }
            
            // Security Summary Card - Vibrant Purple Solid
            Card(
                modifier = Modifier.weight(1f).height(140.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = VibrantPurple)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp).fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(TextWhite.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Lock, contentDescription = null, tint = TextWhite, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Security", color = TextWhite.copy(alpha = 0.9f), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SecurityStatusRow("Smoke", isActive = false)
                        SecurityStatusRow("Motion", isActive = false)
                        SecurityStatusRow("Touch", isActive = false)
                    }
                }
            }
        }
    }
}

@Composable
fun SecurityStatusRow(label: String, isActive: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        val color = if (isActive) VibrantRed else TextWhite
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(if (isActive) VibrantRed else TextWhite.copy(alpha = 0.4f))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, color = color, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun SwitchControlsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Devices", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            
            // Mode Segmented Button
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardWhite)
                    .padding(4.dp)
            ) {
                ModeChip("Manual", isSelected = true)
                ModeChip("Auto", isSelected = false)
                ModeChip("Off", isSelected = false)
            }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Main Light Card
            DeviceCard(
                modifier = Modifier.weight(1f),
                deviceName = "Main Light",
                icon = Icons.Filled.Build,
                isOn = false,
                accentColor = VibrantPink
            )
            // Ceiling Fan Card
            DeviceCard(
                modifier = Modifier.weight(1f),
                deviceName = "Ceiling Fan",
                icon = Icons.Filled.Build,
                isOn = true,
                accentColor = VibrantCyan
            )
        }
    }
}

@Composable
fun ModeChip(text: String, isSelected: Boolean) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) VibrantGreen else Color.Transparent)
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = if (isSelected) TextWhite else TextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun DeviceCard(modifier: Modifier, deviceName: String, icon: ImageVector, isOn: Boolean, accentColor: Color) {
    val activeColor = if (isOn) accentColor else TextSecondary
    val bgColor = if (isOn) accentColor.copy(alpha = 0.1f) else CardWhite
    
    Card(
        modifier = modifier.height(150.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(
            modifier = Modifier.padding(20.dp).fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(), 
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(if (isOn) accentColor else BackgroundColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = if (isOn) TextWhite else TextSecondary, modifier = Modifier.size(24.dp))
                }
                
                Switch(
                    checked = isOn,
                    onCheckedChange = null,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = TextWhite,
                        checkedTrackColor = accentColor,
                        uncheckedThumbColor = BackgroundColor,
                        uncheckedTrackColor = TextSecondary.copy(alpha = 0.3f),
                        uncheckedBorderColor = Color.Transparent
                    )
                )
            }
            
            Column {
                Text(deviceName, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(if (isOn) "ON" else "OFF", color = activeColor, fontSize = 13.sp, fontWeight = FontWeight.Black)
            }
        }
    }
}

@Composable
fun AlarmControlCard() {
    Card(
        modifier = Modifier.fillMaxWidth().height(90.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = VibrantRed)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(54.dp).clip(CircleShape).background(TextWhite.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Warning, contentDescription = null, tint = TextWhite, modifier = Modifier.size(28.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Emergency Alarm", color = TextWhite, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Touch sensor active", color = TextWhite.copy(alpha = 0.8f), fontSize = 13.sp)
                }
            }
            
            Button(
                onClick = { /*TODO*/ },
                colors = ButtonDefaults.buttonColors(containerColor = TextWhite),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("DISMISS", color = VibrantRed, fontWeight = FontWeight.Black, fontSize = 12.sp)
            }
        }
    }
}
