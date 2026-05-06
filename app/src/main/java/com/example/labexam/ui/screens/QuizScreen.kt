package com.example.labexam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.view.View
import android.view.SoundEffectConstants
import android.media.AudioManager
import android.media.ToneGenerator
import com.example.labexam.viewmodel.QuizViewModel
import kotlinx.coroutines.delay
import androidx.compose.ui.viewinterop.AndroidView
import android.widget.ImageView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onNavigateBack: () -> Unit,
    onQuizComplete: () -> Unit
) {
    val progress by viewModel.quizProgress.collectAsState()
    val quizResult by viewModel.quizResult.collectAsState()
    val settings by viewModel.settings.collectAsState()
    val currentQuestion = viewModel.getCurrentQuestion()
    var selectedBeforeSubmit by rememberSaveable { mutableIntStateOf(-1) }
    var lastFeedbackQuestionIndex by rememberSaveable { mutableIntStateOf(-1) }
    var showHint by remember { mutableStateOf(false) }
    val hapticFeedback = LocalHapticFeedback.current
    val view = LocalView.current

    LaunchedEffect(quizResult) {
        if (quizResult != null) onQuizComplete()
    }

    LaunchedEffect(progress.currentQuestionIndex) {
        selectedBeforeSubmit = -1
        showHint = false
    }

    LaunchedEffect(quizResult, progress.currentQuestionIndex, progress.isAnswered, progress.selectedAnswerIndex) {
        if (quizResult != null) return@LaunchedEffect

        if (!progress.isAnswered && progress.currentQuestionIndex == 0 && progress.selectedAnswerIndex == -1 && progress.score == 0) {
            lastFeedbackQuestionIndex = -1
            return@LaunchedEffect
        }

        if (progress.isAnswered && lastFeedbackQuestionIndex != progress.currentQuestionIndex) {
            val isCorrect = viewModel.isCurrentAnswerCorrect()
            playAnswerFeedback(
                isCorrect = isCorrect,
                hapticFeedback = hapticFeedback,
                view = view,
                soundEnabled = settings.isSoundEnabled,
                hapticEnabled = settings.isHapticEnabled
            )
            lastFeedbackQuestionIndex = progress.currentQuestionIndex
        }
    }

    LaunchedEffect(quizResult, progress.currentQuestionIndex, progress.isAnswered, settings.isTimerEnabled) {
        if (quizResult != null) return@LaunchedEffect
        if (!progress.isAnswered && settings.isTimerEnabled) {
            var remaining = progress.timeRemaining
            while (remaining > 0 && !progress.isAnswered) {
                delay(1000)
                remaining -= 1
                viewModel.updateTimer(remaining)
            }
            if (!progress.isAnswered && remaining <= 0) {
                viewModel.finishQuiz()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Question ${progress.currentQuestionIndex + 1}/${progress.totalQuestions}",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    LinearProgressIndicator(
                        progress = { viewModel.getProgressPercentage() / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }

                item {
                    currentQuestion?.let { question ->
                        Text(
                            text = "Score: ${progress.score}/${progress.totalQuestions}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = "${settings.category.displayName} - ${settings.difficulty.displayName}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        if (settings.isTimerEnabled) {
                            Text(
                                text = "Time: ${progress.timeRemaining}s",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (progress.timeRemaining <= 5) Color.Red else MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .padding(vertical = 12.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            AndroidView(
                                modifier = Modifier.fillMaxSize(),
                                factory = { context ->
                                    ImageView(context).apply {
                                        scaleType = ImageView.ScaleType.CENTER_CROP
                                    }
                                },
                                update = { imageView ->
                                    imageView.setImageResource(question.imageResId)
                                }
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = question.questionText,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f)
                            )

                            val hintsEnabled = settings.difficulty == com.example.labexam.model.Difficulty.EASY ||
                                settings.difficulty == com.example.labexam.model.Difficulty.MEDIUM
                            if (hintsEnabled) {
                                Button(
                                    onClick = { showHint = !showHint },
                                    modifier = Modifier.padding(start = 12.dp)
                                ) {
                                    Text(text = if (showHint) "HIDE HINT" else "HINT")
                                }
                            }
                        }

                        if (showHint) {
                            Text(
                                text = buildHint(question),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }
                    }
                }

                if (!progress.isAnswered) {
                    currentQuestion?.let { question ->
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                question.answers.forEachIndexed { index, answer ->
                                    AnswerOptionCard(
                                        answer = answer,
                                        isSelected = selectedBeforeSubmit == index,
                                        onClick = { selectedBeforeSubmit = index }
                                    )
                                }
                            }
                        }

                        item {
                            if (selectedBeforeSubmit != -1) {
                                SubmitButton(onClick = { viewModel.selectAnswer(selectedBeforeSubmit) })
                            }
                        }
                    }
                } else {
                    item {
                        val correctAnswer = currentQuestion?.answers?.getOrNull(currentQuestion.correctAnswerIndex) ?: ""
                        ResultCard(
                            isCorrect = viewModel.isCurrentAnswerCorrect(),
                            correctAnswer = correctAnswer,
                            explanation = viewModel.getCurrentExplanation(),
                            score = progress.score
                        )
                    }

                    item {
                        if (progress.currentQuestionIndex < progress.totalQuestions - 1) {
                            NextButton(onClick = { viewModel.nextQuestion() })
                        } else {
                            FinishButton(onClick = { viewModel.finishQuiz() })
                        }
                    }
                }

                item { Box(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun AnswerOptionCard(
    answer: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface
    val borderColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(2.dp, borderColor, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = answer,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1A5F7A)
            )
        }
    }
}

@Composable
private fun SubmitButton(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "SUBMIT ANSWER",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun ResultCard(
    isCorrect: Boolean,
    correctAnswer: String,
    explanation: String,
    score: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCorrect) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = if (isCorrect) "✓ CORRECT!" else "✗ WRONG!",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (isCorrect) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onErrorContainer
            )

            Text(
                text = if (isCorrect) "You gained +1 point. Total score: $score" else "Correct answer: $correctAnswer",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = explanation,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun NextButton(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "NEXT QUESTION",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun FinishButton(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiary)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "FINISH QUIZ",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onTertiary
            )
        }
    }
}

private suspend fun playAnswerFeedback(
    isCorrect: Boolean,
    hapticFeedback: androidx.compose.ui.hapticfeedback.HapticFeedback,
    view: View,
    soundEnabled: Boolean,
    hapticEnabled: Boolean
) {
    val tone = if (soundEnabled) ToneGenerator(AudioManager.STREAM_ALARM, 100) else null
    try {
        if (soundEnabled) {
            if (isCorrect) {
                view.playSoundEffect(SoundEffectConstants.CLICK)
                tone?.startTone(ToneGenerator.TONE_PROP_BEEP, 220)
            } else {
                view.playSoundEffect(SoundEffectConstants.NAVIGATION_DOWN)
                tone?.startTone(ToneGenerator.TONE_PROP_NACK, 280)
            }
        }

        if (hapticEnabled) {
            if (isCorrect) {
                hapticFeedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            } else {
                hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
            }
        }
        delay(280)
    } finally {
        tone?.release()
    }
}

private fun buildHint(question: com.example.labexam.model.Question): String {
    val hints = when (question.category) {
        com.example.labexam.model.CategoryType.ISLAMIC -> listOf(
            "Focus on mosque architecture, minarets, and medina details.",
            "Look for arches, domes, and Islamic geometric motifs.",
            "Think about major mosques and historic learning centers."
        )
        com.example.labexam.model.CategoryType.ROMAN -> listOf(
            "Look for Roman arches, columns, theaters, or baths.",
            "Focus on classical stonework and forum-like layouts.",
            "Think about famous Roman ruins and city names."
        )
        com.example.labexam.model.CategoryType.PUNIC -> listOf(
            "Focus on Carthage-era clues and Phoenician influence.",
            "Look for coastal sites, ports, and Punic sanctuaries.",
            "Think about pre-Roman towns and Punic heritage."
        )
        com.example.labexam.model.CategoryType.MODERN -> listOf(
            "Focus on 20th-century landmarks and modern civic spaces.",
            "Look for boulevards, museums, bridges, or stadiums.",
            "Think about independence-era monuments and districts."
        )
        com.example.labexam.model.CategoryType.NATURAL -> listOf(
            "Focus on landscapes like lakes, deserts, mountains, or forests.",
            "Look for salt flats, oases, dunes, or protected parks.",
            "Think about UNESCO natural sites and unique terrain."
        )
        com.example.labexam.model.CategoryType.CITIES -> listOf(
            "Focus on city skylines, medinas, and urban landmarks.",
            "Look for coastal vs inland clues and famous districts.",
            "Think about the city known for trade, tourism, or religion."
        )
    }

    return if (hints.isNotEmpty()) {
        "Hints:\n- ${hints.joinToString("\n- ")}"
    } else {
        "Hint: Look for key visual details."
    }
}
