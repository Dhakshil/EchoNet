package com.example.echonet.ui.train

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import com.example.echonet.ui.theme.AppColors
import com.example.echonet.ui.theme.TopBar
import androidx.compose.material3.OutlinedTextField

class TrainFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TrainScreen()
            }
        }
    }
}

// ─────────────────────────────────────────
// TRAIN SCREEN — root composable
// ─────────────────────────────────────────

@Composable
fun TrainScreen() {
    var currentScreen by remember { mutableStateOf("home") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.backgroundPrimary),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        TopBar(
            subtitle = when (currentScreen) {
                "auto" -> "Auto Mode"
                "manual" -> "Manual Mode"
                else -> "Train Your Voice"
            }
        )

        Divider(
            color = AppColors.grayLight,
            thickness = 1.dp,
            modifier = Modifier.fillMaxWidth()
        )

        when (currentScreen) {
            "home" -> TrainHomeContent(
                onAutoClick = { currentScreen = "auto" },
                onManualClick = { currentScreen = "manual" }
            )

            "auto" -> AutoModeContent(
                onBack = { currentScreen = "home" }
            )

            "manual" -> {
                ManualModeContent(onBack = { currentScreen = "home" })
            }
        }
    }
}

// ─────────────────────────────────────────
// TRAIN HOME — mode selection
// ─────────────────────────────────────────

@Composable
fun TrainHomeContent(
    onAutoClick: () -> Unit,
    onManualClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Choose Training Mode",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AppColors.textPrimary
        )

        AutoModeCard(onClick = onAutoClick)
        ManualModeCard(onClick = onManualClick)
    }
}

// ─────────────────────────────────────────
// MODE CARDS
// ─────────────────────────────────────────

@Composable
fun AutoModeCard(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
            .clickable { onClick() }
            .padding(24.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.linearGradient(colors = AppColors.cyanGradient)
                    )
                    .border(
                        1.dp,
                        Brush.linearGradient(
                            colors = listOf(
                                AppColors.purpleLight,
                                AppColors.purpleDark
                            )
                        ),
                        RoundedCornerShape(50)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "A",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Auto Mode",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
                Text(
                    text = "App gives you sentences to speak.",
                    fontSize = 13.sp,
                    color = AppColors.textSecondary
                )
                Text(
                    text = "Guided • Word by word • Automatic",
                    fontSize = 11.sp,
                    color = AppColors.purpleDark
                )
            }
        }
    }
}

@Composable
fun ManualModeCard(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.backgroundSecondary)
            .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
            .clickable { onClick() }
            .padding(24.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.linearGradient(colors = AppColors.cyanGradient)
                    )
                    .border(
                        1.dp,
                        Brush.linearGradient(
                            colors = listOf(
                                AppColors.purpleLight,
                                AppColors.purpleDark
                            )
                        ),
                        RoundedCornerShape(50)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "M",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Manual Mode",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
                Text(
                    text = "Helper types what you say.",
                    fontSize = 13.sp,
                    color = AppColors.textSecondary
                )
                Text(
                    text = "Custom • Helper assisted • Flexible",
                    fontSize = 11.sp,
                    color = AppColors.purpleDark
                )
            }
        }
    }
}

// ─────────────────────────────────────────
// LANGUAGE CHIP
// ─────────────────────────────────────────

@Composable
fun LanguageChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (isSelected)
                    Brush.linearGradient(AppColors.cyanGradient)
                else
                    Brush.linearGradient(
                        listOf(AppColors.backgroundPrimary, AppColors.backgroundPrimary)
                    )
            )
            .border(
                1.dp,
                if (isSelected) AppColors.cyanDark else AppColors.grayLight,
                RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) AppColors.textLight else AppColors.textSecondary,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
    }
}

// ─────────────────────────────────────────
// TRAINING SENTENCES DATA
// ─────────────────────────────────────────

val trainingsentences = mapOf(
    "Telugu" to listOf(
        "నేను బాగున్నాను",
        "మీరు ఎలా ఉన్నారు",
        "నాకు సహాయం కావాలి",
        "ధన్యవాదాలు"
    ),
    "English" to listOf(
        "I am doing well",
        "How are you",
        "I need some help",
        "Thank you"
    ),
    "Kannada" to listOf(
        "ನಾನು ಚೆನ್ನಾಗಿದ್ದೇನೆ",
        "ನೀವು ಹೇಗಿದ್ದೀರಿ",
        "ನನಗೆ ಸಹಾಯ ಬೇಕು",
        "ಧನ್ಯವಾದಗಳು"
    )
)

// ─────────────────────────────────────────
// AUTO MODE CONTENT
// ─────────────────────────────────────────

@Composable
fun AutoModeContent(onBack: () -> Unit) {

    var selectedLanguage by remember { mutableStateOf("Telugu") }
    var currentIndex by remember { mutableStateOf(0) }
    var currentWordIndex by remember { mutableStateOf(0) }

    val sentences = trainingsentences[selectedLanguage] ?: emptyList()
    val currentSentence = if (sentences.isNotEmpty()) sentences[currentIndex] else ""
    val words = currentSentence.split(" ")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // back button
        Row(
            modifier = Modifier
                .clickable { onBack() }
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "←", fontSize = 18.sp, color = AppColors.cyanDark)
            Text(
                text = "Back",
                fontSize = 14.sp,
                color = AppColors.cyanDark,
                fontWeight = FontWeight.Bold
            )
        }

        // language selector
        Text(
            text = "Select Language",
            fontSize = 13.sp,
            color = AppColors.textSecondary,
            fontWeight = FontWeight.Bold
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Telugu", "English", "Kannada").forEach { lang ->
                LanguageChip(
                    label = lang,
                    isSelected = selectedLanguage == lang,
                    onClick = {
                        selectedLanguage = lang
                        currentIndex = 0
                        currentWordIndex = 0
                    }
                )
            }
        }

        // sentence card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(25.dp))
                .background(AppColors.backgroundSecondary)
                .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
                .padding(24.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Sentence ${currentIndex + 1} of ${sentences.size}",
                    fontSize = 12.sp,
                    color = AppColors.cyanDark,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = currentSentence,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
            }
        }

        // word by word label
        Text(
            text = "Speak word by word",
            fontSize = 13.sp,
            color = AppColors.textSecondary,
            fontWeight = FontWeight.Bold
        )

        // word bubbles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            words.forEachIndexed { index, word ->
                val bgBrush = when {
                    index == currentWordIndex ->
                        Brush.linearGradient(colors = AppColors.cyanGradient)

                    index < currentWordIndex ->
                        Brush.linearGradient(
                            colors = listOf(AppColors.success, AppColors.success)
                        )

                    else ->
                        Brush.linearGradient(
                            colors = listOf(AppColors.grayLight, AppColors.grayLight)
                        )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(bgBrush)
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = word,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (index <= currentWordIndex)
                            AppColors.textLight
                        else
                            AppColors.textSecondary
                    )
                }
            }
        }

        // record / next button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50.dp))
                .background(Brush.linearGradient(colors = AppColors.cyanGradient))
                .clickable {
                    if (currentWordIndex < words.size - 1) {
                        currentWordIndex++
                    } else if (currentIndex < sentences.size - 1) {
                        currentIndex++
                        currentWordIndex = 0
                    } else {
                        currentIndex = 0
                        currentWordIndex = 0
                    }
                }
                .padding(vertical = 18.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = when {
                    currentWordIndex < words.size - 1 ->
                        "Record \"${words[currentWordIndex]}\""

                    currentIndex < sentences.size - 1 ->
                        "Next Sentence →"

                    else ->
                        "Start Over"
                },
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textLight
            )
        }
    }
}

// Manual Mode Content
@Composable
fun ManualModeContent(onBack: () -> Unit) {

    var helperText by remember { mutableStateOf("") }

    var confirmedSentence by remember { mutableStateOf("") }

    var currentStep by remember { mutableStateOf(1) }

    var isRecording by remember { mutableStateOf(false) }

    var savedPairs by remember { mutableStateOf(listOf<String>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Back button
        Row(
            modifier = Modifier
                .clickable { onBack() }
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "←", fontSize = 18.sp, color = AppColors.cyanDark)
            Text(
                text = "Back",
                fontSize = 14.sp,
                color = AppColors.cyanDark,
                fontWeight = FontWeight.Bold
            )
        }

        // Step Indicator
        StepIndicator(currentStep = currentStep)

        // Step-1 Helper types
        if (currentStep == 1) {
            Text(
                text = "Helper - type what Person says",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )

            androidx.compose.material3.OutlinedTextField(
                value = helperText,
                onValueChange = { helperText = it },
                placeholder = {
                    Text(
                        text = "Type the sentence here...",
                        color = AppColors.grayMedium
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                minLines = 3,
            )

            // Confirm Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(50))
                    .background(
                        if (helperText.isNotEmpty())
                            Brush.linearGradient(colors = AppColors.cyanGradient)
                        else
                            Brush.linearGradient(listOf(AppColors.grayLight, AppColors.grayLight))
                    )
                    .clickable {
                        if (helperText.isNotEmpty()) {
                            confirmedSentence = helperText
                            currentStep = 2
                        }
                    }
                    .padding(vertical = 18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Confirm Sentence",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (helperText.isNotEmpty())
                        AppColors.textLight
                    else
                        AppColors.grayMedium
                )
            }
        }

        // Step 2 - person A records
        if (currentStep == 2) {
            Text(
                text = "Speak this sentence",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )

            // confirmed sentence disply card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(25.dp))
                    .background(AppColors.backgroundSecondary)
                    .border(2.dp, AppColors.grayLight, RoundedCornerShape(25.dp))
                    .padding(24.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Speak this:",
                        fontSize = 12.sp,
                        color = AppColors.cyanDark,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = confirmedSentence,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary
                    )
                }
            }

            // Mic button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(50.dp))
                    .background(
                        if (isRecording)
                            Brush.linearGradient(colors = AppColors.purpleGradient)
                        else
                            Brush.linearGradient(colors = AppColors.cyanGradient)
                    )
                    .clickable { isRecording = !isRecording }
                    .padding(vertical = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isRecording) "🔴" else "🎙️",
                        fontSize = 22.sp
                    )
                    Text(
                        text = if (isRecording) "Recording... Tap to stop" else "Tap to speak",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textLight
                    )
                }
            }

            // save pair button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(50.dp))
                    .background(Brush.linearGradient(colors = AppColors.purpleGradient))
                    .clickable {
                        if (confirmedSentence.isNotEmpty()) {
                            savedPairs = savedPairs + confirmedSentence
                            helperText = ""
                            confirmedSentence = ""
                            isRecording = false
                            currentStep = 1
                        }
                    }
                    .padding(vertical = 18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Save This Pair",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textLight
                )
            }

            // go back to edit button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        currentStep = 1
                        isRecording = false
                    },
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Edit Sentence",
                    fontSize = 13.sp,
                    color = AppColors.textSecondary
                )
            }
        }

        // saved pairs list
        if (savedPairs.isNotEmpty()) {
            Divider(color = AppColors.grayLight, thickness = 1.dp)

            Text(
                text = "Saved Pairs (${savedPairs.size})",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )

            savedPairs.forEachIndexed { index, sentence ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(AppColors.backgroundSecondary)
                        .border(1.dp, AppColors.grayLight, RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${index + 1}. $sentence",
                            fontSize = 14.sp,
                            color = AppColors.textPrimary
                        )
                        Text(
                            text = "Done",
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

// Step Indicator
@Composable
fun StepIndicator(currentStep: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // step 1 pill
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(50))
                .background(
                    if (currentStep == 1)
                        Brush.linearGradient(colors = AppColors.cyanGradient)
                    else
                        Brush.linearGradient(
                            listOf(AppColors.success, AppColors.success)
                        )
                )
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (currentStep == 1) "1. Helper Types" else "1. Done",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textLight
            )
        }

        // arrow between steps
        Text(text = "→", fontSize = 16.sp, color = AppColors.grayMedium)

        // step 2 pill
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(50))
                .background(
                    if (currentStep == 2)
                        Brush.linearGradient(colors = AppColors.purpleGradient)
                    else
                        Brush.linearGradient(
                            listOf(AppColors.grayLight, AppColors.grayLight)
                        )
                )
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "2. Person Speaks",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (currentStep == 2)
                    AppColors.textLight
                else
                    AppColors.grayMedium
            )
        }
    }
}