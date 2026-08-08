package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PrimaryButton
import com.example.ui.components.StatusBadge
import com.example.ui.theme.*

@Composable
fun OnboardingScreen(
    initialName: String = "Arjun Sharma",
    initialCollege: String = "IIT Bombay",
    onComplete: (name: String, college: String, track: String, exp: String, goal: String) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var college by remember { mutableStateOf(initialCollege) }
    var selectedTrack by remember { mutableStateOf("Fullstack Web Development") }
    var selectedExp by remember { mutableStateOf("Intermediate") }
    var selectedGoal by remember { mutableStateOf("Build Apps & Tech Interviews") }

    val tracks = listOf(
        "Fullstack Web Development",
        "Frontend Development",
        "Backend Development",
        "Mobile Development",
        "AI/ML",
        "Data Science",
        "Cybersecurity"
    )

    val expLevels = listOf("Beginner", "Intermediate", "Advanced")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(24.dp)
    ) {
        StatusBadge(text = "STEP 1 OF 1 • STUDENT SETUP", color = BrandPurple)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Welcome to Mission 60",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Text(
            text = "Personalize your learning track and daily mission goals.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )

        // Inputs
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Your Name", color = TextSecondary) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BrandPurple,
                unfocusedBorderColor = BorderColor,
                focusedLabelColor = BrandPurple,
                cursorColor = BrandPurple
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = college,
            onValueChange = { college = it },
            label = { Text("College / Institution", color = TextSecondary) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BrandPurple,
                unfocusedBorderColor = BorderColor,
                focusedLabelColor = BrandPurple,
                cursorColor = BrandPurple
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Select Learning Track",
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Tracks Selection Chips
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            tracks.take(4).forEach { tr ->
                val isSelected = selectedTrack == tr
                Surface(
                    onClick = { selectedTrack = tr },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .border(
                            1.dp,
                            if (isSelected) BrandPurple else BorderColor,
                            RoundedCornerShape(12.dp)
                        ),
                    color = if (isSelected) BrandPurple.copy(alpha = 0.15f) else SurfaceBase
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = tr,
                            color = if (isSelected) BrandPurple else TextPrimary,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 14.sp
                        )
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null,
                                tint = BrandPurple,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        PrimaryButton(
            text = "Initialize My Dashboard",
            onClick = {
                onComplete(name, college, selectedTrack, selectedExp, selectedGoal)
            },
            icon = Icons.Filled.ArrowForward,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
