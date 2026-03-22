package com.example.echonet.ui.home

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Divider
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.echonet.ui.theme.AppColors
import com.example.echonet.ui.theme.TopBar


class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                HomeScreen()
            }
        }
    }
}


// HomeScreen
@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.backgroundSecondary)
            .padding(bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp),
    )
    {
        TopBar("Your Voice, understand.")
        Divider(
            color = AppColors.grayLight,
            thickness = 1.dp,
            modifier = Modifier.fillMaxWidth()
        )

        // scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            GreetingCard()
            ProgressCard()
            StartMediatingButton(
                onClick = {

                }
            )
        }
    }
}


// GreetingCard - Welcome screen
@Composable
fun GreetingCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 20.dp)
            .clip(RoundedCornerShape(25))
            .background(
                Color.Transparent
            )
            .border(2.dp, AppColors.grayMedium, RoundedCornerShape(25))
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Hey there!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.cyanDark
            )
            Text(
                text = "EchoNet is ready to learn your voice.",
                fontSize = 16.sp,
                color = AppColors.textPrimary
            )
            Text(
                text = "Start training to personalize your AI.",
                fontSize = 14.sp,
                color = AppColors.textSecondary
            )
        }
    }
}

// ProgressCard - shows training progress
@Composable
fun ProgressCard() {

    val sessionsCompleted = 3
    val totalSessions = 10
    val progress = sessionsCompleted.toFloat() / totalSessions.toFloat()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp)
            .clip(RoundedCornerShape(25))
            .background(AppColors.grayLight)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Training Progress",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )

            // Progress Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(AppColors.grayDark)
                    .border(1.5.dp, AppColors.grayMedium, RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .height(12.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.linearGradient(AppColors.cyanGradient)
                        )
                )
            }

            // Sessions text below the bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "$sessionsCompleted / $totalSessions sessions",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
            }
            Text(
                text = "Keep training to improve your AI for better results!",
                fontSize = 12.sp,
                color = AppColors.textSecondary
            )
        }

    }
}

// StartMediatingButton - main action button
@Composable
fun StartMediatingButton(onClick: () -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 10.dp)
            .clip(RoundedCornerShape(50))
            .background(AppColors.cyanDark)
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors =
                        listOf(AppColors.cyanLight, AppColors.purpleDark)
                ),
                shape = RoundedCornerShape(50)
            )
            .padding(vertical = 18.dp)
            .then(Modifier.clickable { onClick() }),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Start Mediating",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
        )
    }
}