package com.example.echonet.ui.mediator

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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import com.example.echonet.ui.theme.AppColors
import com.example.echonet.ui.theme.TopBar

class MediatorFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply{
            setContent {
                MediatorScreen()
            }
        }
    }
}

// Mediator Screen
@Composable
fun MediatorScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.backgroundSecondary),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        TopBar(subtitle = "Your voice, understood.")

        Divider(
            color = AppColors.grayLight,
            thickness = 1.dp,
            modifier = Modifier.fillMaxWidth()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MediatorInstructions()
            MicButton()
            OutputBox()
            LanguageToggle()
        }
    }
}

// Mediator Instructions
@Composable
fun MediatorInstructions() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "Ready to listen",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Tap the Mic and start speaking.\nAI will translate you in real time.",
            fontSize = 14.sp,
            color = AppColors.textSecondary,
            textAlign = TextAlign.Center
        )
    }
}

// Mic Button

@Composable
fun MicButton() {
    var isListening by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .size(140.dp)
            .clip(RoundedCornerShape(50))
            .background(
                Brush.linearGradient(colors = if (isListening)
                AppColors.purpleGradient
                else
                AppColors.cyanGradient
                )
            )
            .border(
                width = 3.dp,
                brush = Brush.linearGradient(
                    colors = if (isListening)
                    listOf(AppColors.purpleLight, AppColors.purpleDark)
                    else
                    listOf(AppColors.cyanLight, AppColors.purpleDark)
                ),
                shape = RoundedCornerShape(50)
            )
            .clickable {
                isListening = !isListening
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = if (isListening) "🔴" else "🎙️",
                fontSize = 36.sp
            )
            Text(
                text = if (isListening) "Listening..." else "Tap to speak",
                fontSize = 12.sp,
                color = AppColors.grayDark,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Output Box - shows what AI understood
@Composable
fun OutputBox() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
            .padding(24.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "AI Output",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.cyanDark
            )
            Text(
                text = "Your translated speed will appear here (UI demonstration purpose)...",
                fontSize = 16.sp,
                color = AppColors.textSecondary
            )
        }
    }
}

// Language toggle switch
@Composable
fun LanguageToggle() {
    var isEnglish by remember { mutableStateOf(true) }

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.grayLight, RoundedCornerShape(50))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        // English Option
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(
                    if (isEnglish)
                    Brush.linearGradient(colors = AppColors.cyanGradient)
                    else
                    Brush.linearGradient(colors = listOf(
                        AppColors.backgroundSecondary,
                        AppColors.backgroundSecondary
                    ))
                )
                .clickable { isEnglish = true }
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Text(
                text = "English",
                fontSize = 13.sp,
                fontWeight = if (isEnglish) FontWeight.Bold else FontWeight.Normal,
                color = if (isEnglish) AppColors.textLight else AppColors.textSecondary
            )
        }

        // Same language option
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(
                    if (!isEnglish)
                    Brush.linearGradient(colors = AppColors.cyanGradient)
                    else
                    Brush.linearGradient(
                        colors = listOf(
                            AppColors.backgroundSecondary,
                            AppColors.backgroundSecondary
                        )
                    )
                )
                .clickable { isEnglish = false }
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Text(
                text = "Same Language",
                fontSize = 13.sp,
                fontWeight = if (!isEnglish) FontWeight.Bold else FontWeight.Normal,
                color = if (!isEnglish) AppColors.textLight else AppColors.textSecondary
            )
        }
    }
}