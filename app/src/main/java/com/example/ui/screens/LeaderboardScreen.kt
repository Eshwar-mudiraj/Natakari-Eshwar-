package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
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
import com.example.data.LeaderboardEntity
import com.example.ui.components.StatusBadge
import com.example.ui.theme.*

@Composable
fun LeaderboardScreen(
    leaderboard: List<LeaderboardEntity>,
    selectedFilter: String,
    onFilterChange: (String) -> Unit
) {
    val filters = listOf("Global", "College", "Weekly")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(20.dp)
    ) {
        StatusBadge(text = "ACADEMIC LEADERBOARD", color = BrandPurple)

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Student Rankings",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Text(
            text = "Compete with top coders across premier engineering colleges.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
        )

        // Filter Pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceLow)
                .border(1.dp, BorderColor, RoundedCornerShape(12.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            filters.forEach { filter ->
                val isSelected = selectedFilter == filter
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
                        .clickable { onFilterChange(filter) }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = filter,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) BrandPurple else TextSecondary,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Leaderboard List
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            itemsIndexed(leaderboard) { idx, item ->
                val isUser = item.isCurrentUser
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(
                            1.dp,
                            if (isUser) BrandPurple else BorderColor,
                            RoundedCornerShape(16.dp)
                        ),
                    color = if (isUser) SurfaceMedium else SurfaceBase
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Rank Badge
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(
                                    when (item.rank) {
                                        1 -> OrangeFlame.copy(alpha = 0.2f)
                                        2 -> SecondaryBlueGray.copy(alpha = 0.2f)
                                        3 -> BrandPurple.copy(alpha = 0.2f)
                                        else -> SurfaceLow
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (item.rank <= 3) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = null,
                                    tint = when (item.rank) {
                                        1 -> OrangeFlame
                                        2 -> SecondaryBlueGray
                                        else -> BrandPurple
                                    },
                                    modifier = Modifier.size(18.dp)
                                )
                            } else {
                                Text(
                                    text = "${item.rank}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextSecondary,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        // User Info
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = item.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = if (isUser) BrandPurple else TextPrimary
                                )
                                if (isUser) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    StatusBadge(text = "YOU", color = BrandPurple)
                                }
                            }
                            Text(
                                text = "${item.college} • Day ${item.completedDays}/60",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }

                        // XP & Streak
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "${item.xp} XP",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = TextPrimary,
                                fontFamily = FontFamily.Monospace
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = OrangeFlame,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(
                                    text = "${item.streak} d",
                                    fontSize = 11.sp,
                                    color = TextSecondary,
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
