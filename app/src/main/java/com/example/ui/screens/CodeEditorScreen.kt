package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MissionEntity
import com.example.ui.components.PrimaryButton
import com.example.ui.components.SecondaryButton
import com.example.ui.components.StatusBadge
import com.example.ui.theme.*

@Composable
fun CodeEditorScreen(
    mission: MissionEntity?,
    code: String,
    previewCode: String,
    validationResult: String?,
    isValidating: Boolean,
    aiReview: String?,
    onCodeChange: (String) -> Unit,
    onRunPreview: () -> Unit,
    onSubmitMission: () -> Unit,
    onResetCode: () -> Unit,
    onRequestAiReview: () -> Unit,
    onBack: () -> Unit
) {
    val m = mission ?: com.example.data.SeedData.getInitialMissions().find { it.day == 12 }!!
    var selectedTab by remember { mutableStateOf(0) } // 0: Code, 1: Live Preview, 2: AI Review

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(16.dp)
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Column {
                    Text(
                        text = "MISSION CONTROL CODE EDITOR",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandPurple,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Day ${m.day}: ${m.title}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }

            IconButton(onClick = onResetCode) {
                Icon(
                    imageVector = Icons.Filled.RestartAlt,
                    contentDescription = "Reset Starter Code",
                    tint = TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Editor / Preview / AI Review Tab Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceLow)
                .border(1.dp, BorderColor, RoundedCornerShape(12.dp))
                .padding(4.dp)
        ) {
            val tabs = listOf("HTML/CSS Code", "Live Preview", "AI Review")
            tabs.forEachIndexed { idx, label ->
                val isSelected = selectedTab == idx
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) SurfaceBase else Color.Transparent)
                        .border(
                            1.dp,
                            if (isSelected) BrandPurple else Color.Transparent,
                            RoundedCornerShape(8.dp)
                        )
                        .clickable { selectedTab = idx }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) BrandPurple else TextSecondary,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Editor Body
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceBase)
                .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    // Code Text Field
                    Column(modifier = Modifier.fillMaxSize()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "index.html",
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                color = TextSecondary
                            )
                            StatusBadge(text = "LIVE SYNTAX MATCH", color = GreenAccent)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = code,
                            onValueChange = onCodeChange,
                            modifier = Modifier
                                .fillMaxSize()
                                .background(SurfaceLow, RoundedCornerShape(12.dp)),
                            textStyle = TextStyle(
                                fontFamily = FontFamily.Monospace,
                                fontSize = 13.sp,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BrandPurple,
                                unfocusedBorderColor = BorderColor,
                                cursorColor = BrandPurple
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
                1 -> {
                    // Live Preview Mock Renderer
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "LIVE VIEWPORT SIMULATOR",
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            color = TextSecondary,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Surface(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(1.dp, BorderColor, RoundedCornerShape(16.dp)),
                            color = SurfaceMedium,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp)
                            ) {
                                Column(modifier = Modifier.fillMaxSize()) {
                                    Text(
                                        text = "Viewport Content",
                                        fontSize = 12.sp,
                                        color = TextSecondary
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "Mobile App Canvas (375px)",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                }

                                // Render simulated nav bar at bottom
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SurfaceBase)
                                        .border(1.dp, BorderColor, RoundedCornerShape(12.dp))
                                        .padding(12.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceAround,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Icon(
                                                imageVector = Icons.Filled.Home,
                                                contentDescription = null,
                                                tint = BrandPurple,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Text(
                                                text = "Home",
                                                fontSize = 10.sp,
                                                color = BrandPurple,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Icon(
                                                imageVector = Icons.Filled.Rocket,
                                                contentDescription = null,
                                                tint = TextSecondary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Text(
                                                text = "Missions",
                                                fontSize = 10.sp,
                                                color = TextSecondary
                                            )
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Icon(
                                                imageVector = Icons.Filled.Person,
                                                contentDescription = null,
                                                tint = TextSecondary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Text(
                                                text = "Profile",
                                                fontSize = 10.sp,
                                                color = TextSecondary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                2 -> {
                    // AI Review Panel
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            StatusBadge(
                                text = "🤖 GEMINI AI CODE REVIEWER",
                                color = BrandPurple
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            if (aiReview == null) {
                                Text(
                                    text = "Click 'Analyze Code with Gemini' to generate instant intelligent architectural & style feedback.",
                                    fontSize = 13.sp,
                                    color = TextSecondary,
                                    lineHeight = 20.sp
                                )
                            } else {
                                Text(
                                    text = aiReview,
                                    fontSize = 13.sp,
                                    color = TextPrimary,
                                    lineHeight = 20.sp,
                                    fontFamily = FontFamily.SansSerif
                                )
                            }
                        }

                        PrimaryButton(
                            text = "Analyze Code with Gemini",
                            onClick = onRequestAiReview,
                            icon = Icons.Filled.AutoAwesome,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        // Validation Results Alert Banner
        if (validationResult != null) {
            Spacer(modifier = Modifier.height(10.dp))
            val isSuccess = validationResult.contains("SUCCESS")
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        if (isSuccess) GreenAccent else OrangeFlame,
                        RoundedCornerShape(12.dp)
                    ),
                color = SurfaceMedium,
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isSuccess) Icons.Filled.CheckCircle else Icons.Filled.Error,
                        contentDescription = null,
                        tint = if (isSuccess) GreenAccent else OrangeFlame,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = validationResult,
                        fontSize = 12.sp,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Footer Action Controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SecondaryButton(
                text = "Run Preview",
                onClick = {
                    onRunPreview()
                    selectedTab = 1
                },
                icon = Icons.Filled.PlayArrow,
                modifier = Modifier.weight(1f)
            )

            PrimaryButton(
                text = if (isValidating) "Validating..." else "Submit Mission",
                onClick = onSubmitMission,
                icon = Icons.Filled.Send,
                enabled = !isValidating,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
