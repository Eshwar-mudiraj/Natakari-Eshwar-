package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class NavDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val mainNavDestinations = listOf(
    NavDestination("dashboard", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    NavDestination("mission/12", "Missions", Icons.Filled.RocketLaunch, Icons.Outlined.RocketLaunch),
    NavDestination("focus/12", "Focus", Icons.Filled.Timer, Icons.Outlined.Timer),
    NavDestination("leaderboard", "Leaderboard", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents),
    NavDestination("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person)
)

val extraNavDestinations = listOf(
    NavDestination("auth", "Login / Register", Icons.Filled.Lock, Icons.Outlined.Lock),
    NavDestination("achievements", "Achievements", Icons.Filled.MilitaryTech, Icons.Outlined.MilitaryTech),
    NavDestination("developer", "Dev Interface", Icons.Filled.Terminal, Icons.Outlined.Terminal),
    NavDestination("settings", "Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    currentRoute: String,
    streak: Int,
    xp: Int,
    onNavigate: (String) -> Unit
) {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onNavigate("dashboard") }
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(BrandContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Terminal,
                        contentDescription = "ABTalks Logo",
                        tint = BackgroundDark,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "ABTalks 60",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = BrandPurple,
                    fontFamily = FontFamily.Monospace
                )
            }
        },
        actions = {
            // Flame streak badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(SurfaceMedium)
                    .border(1.dp, BorderColor, RoundedCornerShape(20.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.LocalFireDepartment,
                        contentDescription = "Streak",
                        tint = OrangeFlame,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$streak d",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            // XP badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(BrandPurple.copy(alpha = 0.15f))
                    .border(1.dp, BrandPurple.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "$xp XP",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandPurple,
                    fontFamily = FontFamily.Monospace
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            IconButton(onClick = { onNavigate("auth") }) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "Login / Sign Up",
                    tint = BrandPurple,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = SurfaceLow
        )
    )
}

@Composable
fun AppBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    NavigationBar(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.navigationBars)
            .border(1.dp, BorderColor, RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
        containerColor = SurfaceLow,
        tonalElevation = 8.dp
    ) {
        mainNavDestinations.forEach { item ->
            val isSelected = currentRoute == item.route || currentRoute.startsWith(item.route.split("/")[0])
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(item.route) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label,
                        modifier = Modifier.size(22.dp)
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        fontFamily = FontFamily.SansSerif
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BackgroundDark,
                    selectedTextColor = BrandPurple,
                    indicatorColor = BrandPurple,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary
                )
            )
        }
    }
}

@Composable
fun DesktopSidebar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxHeight()
            .width(240.dp)
            .border(1.dp, BorderColor),
        color = SurfaceLow
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxHeight()
        ) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(BrandContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Terminal,
                        contentDescription = "Logo",
                        tint = BackgroundDark,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "ABTalks 60",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = BrandPurple,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Student Platform",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Main Destinations
            Text(
                text = "MAIN MENU",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondary,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(start = 12.dp, bottom = 8.dp)
            )

            mainNavDestinations.forEach { dest ->
                val isSelected = currentRoute == dest.route || currentRoute.startsWith(dest.route.split("/")[0])
                SidebarItem(
                    dest = dest,
                    isSelected = isSelected,
                    onClick = { onNavigate(dest.route) }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "DEVELOPER TOOLS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondary,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(start = 12.dp, bottom = 8.dp)
            )

            extraNavDestinations.forEach { dest ->
                val isSelected = currentRoute == dest.route
                SidebarItem(
                    dest = dest,
                    isSelected = isSelected,
                    onClick = { onNavigate(dest.route) }
                )
            }
        }
    }
}

@Composable
private fun SidebarItem(
    dest: NavDestination,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp)),
        color = if (isSelected) BrandPurple.copy(alpha = 0.15f) else Color.Transparent,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (isSelected) dest.selectedIcon else dest.unselectedIcon,
                contentDescription = dest.label,
                tint = if (isSelected) BrandPurple else TextSecondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = dest.label,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) BrandPurple else TextPrimary
            )
        }
    }
}
