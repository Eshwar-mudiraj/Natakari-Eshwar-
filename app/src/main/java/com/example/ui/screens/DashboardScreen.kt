package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MissionEntity
import com.example.data.UserEntity
import com.example.ui.components.PrimaryButton
import com.example.ui.components.SecondaryButton
import com.example.ui.components.StatCard
import com.example.ui.components.StatusBadge
import com.example.ui.theme.*

@Composable
fun DashboardScreen(
    user: UserEntity?,
    missions: List<MissionEntity>,
    onOpenMission: (Int) -> Unit,
    onOpenFocusMode: (Int) -> Unit,
    onOpenCodeEditor: (Int) -> Unit,
    onSetDashboardState: (String) -> Unit
) {
    val currentUser = user ?: com.example.data.SeedData.initialUser
    val currentDay = currentUser.currentDay
    val todayMission = missions.find { it.day == currentDay } ?: missions.find { it.day == 12 }

    val completedCount = missions.count { it.status == "completed" }
    val completionPercent = Math.round((completedCount.toFloat() / 60f) * 100)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Welcome Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Good evening, ${currentUser.name.split(" ").firstOrNull() ?: "Arjun"}",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimary
                        )
                        Text(
                            text = "Ready for today's mission?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(BrandContainer.copy(alpha = 0.2f))
                            .border(1.dp, BrandPurple, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = currentUser.name.take(1),
                            fontWeight = FontWeight.Bold,
                            color = BrandPurple,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 18.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Key Stats Grid
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard(
                        title = "Progress",
                        value = "Day $currentDay/60",
                        subtitle = "$completionPercent% Complete",
                        icon = Icons.Filled.RocketLaunch,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "Streak",
                        value = "${currentUser.streak} Days",
                        subtitle = "Top 15% Standing",
                        icon = Icons.Filled.LocalFireDepartment,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // State Banners (First-Day / Missed-Day Recovery / Completed)
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
                if (currentUser.isFirstDay) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .border(1.dp, BrandPurple, RoundedCornerShape(16.dp)),
                        color = SurfaceMedium
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = BrandPurple,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Welcome to Mission 60!",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Your 60-day journey starts today. Complete Day 1 to build momentum.",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                } else if (currentUser.isMissedDayState) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .border(1.dp, OrangeFlame, RoundedCornerShape(16.dp)),
                        color = SurfaceMedium
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = null,
                                tint = OrangeFlame,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Missed yesterday? Keep moving.",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Your streak is protected. Resume Day $currentDay to stay on track.",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                } else if (currentUser.isCompletedState) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .border(1.dp, GreenAccent, RoundedCornerShape(16.dp)),
                        color = SurfaceMedium
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = GreenAccent,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Mission Completed!",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "+100 XP awarded. Next mission unlocked.",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Interactive Dashboard State Demo Switcher
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "STATE DEMO TOGGLES:",
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        color = TextSecondary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        FilterChip(
                            selected = currentUser.isFirstDay,
                            onClick = { onSetDashboardState("first_day") },
                            label = { Text("First Day", fontSize = 10.sp) }
                        )
                        FilterChip(
                            selected = currentUser.isMissedDayState,
                            onClick = { onSetDashboardState("missed_day") },
                            label = { Text("Missed", fontSize = 10.sp) }
                        )
                        FilterChip(
                            selected = !currentUser.isFirstDay && !currentUser.isMissedDayState,
                            onClick = { onSetDashboardState("active") },
                            label = { Text("Active", fontSize = 10.sp) }
                        )
                    }
                }
            }
        }

        // Today's Mission Card
        item {
            if (todayMission != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, BrandPurple, RoundedCornerShape(24.dp)),
                    color = SurfaceBase
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusBadge(
                                text = "DAY ${todayMission.day} • TODAY'S MISSION",
                                color = BrandPurple
                            )
                            Text(
                                text = "${todayMission.estimatedTime} • ${todayMission.difficulty}",
                                fontSize = 12.sp,
                                color = TextSecondary,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = todayMission.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = todayMission.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            lineHeight = 20.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            PrimaryButton(
                                text = "Start Mission",
                                onClick = { onOpenMission(todayMission.day) },
                                icon = Icons.Filled.PlayArrow,
                                modifier = Modifier.weight(1f)
                            )
                            SecondaryButton(
                                text = "Focus Mode",
                                onClick = { onOpenFocusMode(todayMission.day) },
                                icon = Icons.Filled.Timer,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // 60-Day Journey Roadmap
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Text(
                    text = "60-DAY JOURNEY MAP",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandPurple,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Grid representation of days 1 to 60
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    val rows = 10
                    val cols = 6
                    for (r in 0 until rows) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            for (c in 0 until cols) {
                                val dayNum = r * cols + c + 1
                                val mission = missions.find { it.day == dayNum }
                                val status = mission?.status ?: if (dayNum < currentDay) "completed" else if (dayNum == currentDay) "current" else "locked"

                                val isCurrent = dayNum == currentDay
                                val isCompleted = status == "completed"

                                val bgColor = when {
                                    isCurrent -> BrandContainer.copy(alpha = 0.3f)
                                    isCompleted -> SurfaceMedium
                                    else -> SurfaceLow
                                }

                                val borderColor = when {
                                    isCurrent -> BrandPurple
                                    isCompleted -> BrandPurple.copy(alpha = 0.4f)
                                    else -> BorderColor
                                }

                                val textColor = when {
                                    isCurrent -> BrandPurple
                                    isCompleted -> TextPrimary
                                    else -> TextSecondary.copy(alpha = 0.5f)
                                }

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(bgColor)
                                        .border(1.dp, borderColor, RoundedCornerShape(10.dp))
                                        .clickable {
                                            if (dayNum <= currentDay) {
                                                onOpenMission(dayNum)
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isCompleted) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Filled.Check,
                                                contentDescription = null,
                                                tint = BrandPurple,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer(modifier = Modifier.width(2.dp))
                                            Text(
                                                text = "$dayNum",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = textColor,
                                                fontFamily = FontFamily.Monospace
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = if (status == "locked") "$dayNum 🔒" else "$dayNum",
                                            fontSize = 11.sp,
                                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                                            color = textColor,
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
