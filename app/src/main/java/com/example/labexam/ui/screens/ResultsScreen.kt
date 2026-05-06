package com.example.labexam.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labexam.data.UserStatsStore
import com.example.labexam.viewmodel.QuizViewModel

/**
 * Results screen displayed after quiz completion
 * Shows final score, percentage, and performance message
 *
 * @param viewModel QuizViewModel providing quiz results
 * @param onReturnToCategory Callback to return to categories
 */
@Composable
fun ResultsScreen(
    viewModel: QuizViewModel,
    onRetryQuiz: () -> Unit,
    onReturnToCategory: () -> Unit
) {
    val quizResult by viewModel.quizResult.collectAsState()
    val settings by viewModel.settings.collectAsState()
    val context = LocalContext.current
    val statsStore = remember(context) { UserStatsStore(context) }

    LaunchedEffect(quizResult) {
        val result = quizResult
        if (result != null) {
            statsStore.updateAfterQuiz(result.finalScore, result.totalQuestions)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        quizResult?.let { result ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn() + scaleIn()
                ) {
                    // Score Circle
                    Box(
                        modifier = Modifier
                            .size(150.dp)
                            .background(
                                color = getScoreColor(result.percentage),
                                shape = CircleShape
                            )
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "${result.percentage}%",
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = "Score",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                // Results Title
                Text(
                    text = "Quiz Complete!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 32.dp)
                )

                Text(
                    text = "${settings.category.displayName} - ${settings.difficulty.displayName}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )

                // Performance Message
                Text(
                    text = result.performanceMessage,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 16.dp, bottom = 32.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                // Score Details Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Score Item
                        ScoreDetailItem(
                            label = "Correct Answers",
                            value = "${result.finalScore}/${result.totalQuestions}"
                        )

                        // Percentage Item
                        ScoreDetailItem(
                            label = "Accuracy",
                            value = "${result.percentage}%"
                        )

                        // Performance Item
                        ScoreDetailItem(
                            label = "Performance",
                            value = when {
                                result.percentage >= 90 -> "Excellent"
                                result.percentage >= 75 -> "Very Good"
                                result.percentage >= 60 -> "Good"
                                result.percentage >= 45 -> "Fair"
                                else -> "Needs Improvement"
                            }
                        )
                    }
                }

                // Buttons Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Retry Button
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                viewModel.startQuiz()
                                onRetryQuiz()
                            },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "RETRY",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }

                    // Menu Button
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                viewModel.resetQuiz()
                                onReturnToCategory()
                            },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "CATEGORIES",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Composable for score detail item in results card
 */
@Composable
private fun ScoreDetailItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

/**
 * Get color based on score percentage
 */
private fun getScoreColor(percentage: Int): Color {
    return when {
        percentage >= 90 -> Color(0xFF28A745) // Green
        percentage >= 75 -> Color(0xFF20C997) // Teal
        percentage >= 60 -> Color(0xFFFFC107) // Amber
        percentage >= 45 -> Color(0xFFFF9800) // Orange
        else -> Color(0xFFDC3545) // Red
    }
}
