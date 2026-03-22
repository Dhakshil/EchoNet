package com.example.echonet.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import com.example.echonet.ui.theme.AppColors
import com.example.echonet.ui.theme.TopBar

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                ProfileScreen()
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.backgroundPrimary)
        // backgroundPrimary = white
        // cleaner than backgroundSecondary for a root screen
    ) {
        TopBar(subtitle = "Profile")
        // fixed — was showing wrong subtitle before

        Divider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 1.dp,
            color = AppColors.grayLight
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileAvatar()
            StatsCard()
            PreferencesCard()
            ResetButton(onClick = {
                // reset logic comes with Firebase later
            })
        }
    }
}

// ─────────────────────────────────────────
// AVATAR
// ─────────────────────────────────────────

@Composable
fun ProfileAvatar() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.linearGradient(colors = AppColors.cyanGradient)
                )
                .border(
                    width = 3.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(AppColors.cyanLight, AppColors.purpleDark)
                    ),
                    shape = RoundedCornerShape(50)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "D",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textLight
                // textLight = white — readable on gradient background
                // was textPrimary before = dark on dark = invisible
            )
        }

        Text(
            text = "Dhakshil",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.textPrimary
        )

        Text(
            text = "cdhakshil@gmail.com",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            // Normal weight — email doesn't need to be bold
            color = AppColors.textSecondary
            // muted color — secondary info
        )
    }
}

// ─────────────────────────────────────────
// STATS CARD
// ─────────────────────────────────────────

@Composable
fun StatsCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Training Overview",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )
        }

        Divider(color = AppColors.grayLight, thickness = 1.dp)

        StatRow(icon = "🎓", label = "Sessions Completed", value = "3")
        Divider(color = AppColors.grayLight, thickness = 1.dp)
        StatRow(icon = "🧠", label = "Patterns Learned", value = "12")
        Divider(color = AppColors.grayLight, thickness = 1.dp)
        StatRow(icon = "⏱️", label = "Total Train Time", value = "24 min")
    }
}

// ─────────────────────────────────────────
// STAT ROW
// ─────────────────────────────────────────

@Composable
fun StatRow(icon: String, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = icon, fontSize = 18.sp)
            Text(
                text = label,
                fontSize = 14.sp,
                color = AppColors.textSecondary
            )
        }
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.cyanDark
            // cyanDark for values — makes numbers pop visually
        )
    }
}

// ─────────────────────────────────────────
// PREFERENCES CARD
// ─────────────────────────────────────────

@Composable
fun PreferencesCard() {

    val languages = listOf("Telugu", "Kannada", "Hindi", "English")
    var selectedLanguage by remember { mutableStateOf("Telugu") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "⚙️", fontSize = 18.sp)
            Text(
                text = "Preferences",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )
        }

        Divider(color = AppColors.grayLight, thickness = 1.dp)

        Text(
            text = "Primary Language",
            fontSize = 14.sp,
            color = AppColors.textSecondary,
        )

        // language chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            languages.forEach { language ->
                ProfileLanguageChip(
                    label = language,
                    isSelected = selectedLanguage == language,
                    onClick = { selectedLanguage = language }
                )
            }
        }
    }
}

// ─────────────────────────────────────────
// PROFILE LANGUAGE CHIP
// ─────────────────────────────────────────

@Composable
fun ProfileLanguageChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(
                if (isSelected)
                    Brush.linearGradient(colors = AppColors.cyanGradient)
                else
                    Brush.linearGradient(
                        colors = listOf(
                            AppColors.backgroundPrimary,
                            AppColors.backgroundPrimary
                        )
                    )
            )
            .border(
                width = 1.5.dp,
                color = if (isSelected) AppColors.cyanDark else AppColors.grayLight,
                shape = RoundedCornerShape(50)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) AppColors.textLight else AppColors.textSecondary
        )
    }
}

// ─────────────────────────────────────────
// RESET BUTTON
// ─────────────────────────────────────────

@Composable
fun ResetButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50.dp))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.error, RoundedCornerShape(50.dp))
            .clickable { onClick() }
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Reset Training Data",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.error
            )
        }
    }
}