@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.labexam.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labexam.R
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.viewmodel.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultyScreen(
    viewModel: QuizViewModel,
    onNavigateBack: () -> Unit,
    onStartQuiz: () -> Unit
) {
    val settings by viewModel.settings.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Select Difficulty",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 18.sp,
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = settings.category.displayName,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                DifficultyCard(
                    icon = Icons.Filled.Star,
                    title = Difficulty.EASY.displayName,
                    subtitle = "Famous landmarks",
                    info = "15 seconds per question",
                    selected = settings.difficulty == Difficulty.EASY,
                    backgroundRes = getCategoryDifficultyImageRes(settings.category, Difficulty.EASY),
                    onPlay = {
                        viewModel.selectDifficulty(Difficulty.EASY)
                        viewModel.startQuiz()
                        onStartQuiz()
                    }
                )

                DifficultyCard(
                    icon = Icons.Filled.FlashOn,
                    title = Difficulty.MEDIUM.displayName,
                    subtitle = "Historical sites",
                    info = "20 seconds per question",
                    selected = settings.difficulty == Difficulty.MEDIUM,
                    backgroundRes = getCategoryDifficultyImageRes(settings.category, Difficulty.MEDIUM),
                    onPlay = {
                        viewModel.selectDifficulty(Difficulty.MEDIUM)
                        viewModel.startQuiz()
                        onStartQuiz()
                    }
                )

                DifficultyCard(
                    icon = Icons.Filled.LocalFireDepartment,
                    title = Difficulty.HARD.displayName,
                    subtitle = "Archaeological details",
                    info = "15 seconds, no hints",
                    selected = settings.difficulty == Difficulty.HARD,
                    backgroundRes = getCategoryDifficultyImageRes(settings.category, Difficulty.HARD),
                    onPlay = {
                        viewModel.selectDifficulty(Difficulty.HARD)
                        viewModel.startQuiz()
                        onStartQuiz()
                    }
                )

                Spacer(modifier = Modifier.weight(0.4f))

                Box(modifier = Modifier.fillMaxWidth()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.CenterEnd),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "GAME OPTIONS",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.secondary,
                                letterSpacing = 0.5.sp,
                                modifier = Modifier.align(Alignment.End)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OptionToggle(
                                    label = "Timer",
                                    checked = settings.isTimerEnabled,
                                    onCheckedChange = viewModel::toggleTimer
                                )
                                OptionToggle(
                                    label = "Sound",
                                    checked = settings.isSoundEnabled,
                                    onCheckedChange = viewModel::toggleSound
                                )
                                OptionToggle(
                                    label = "Haptics",
                                    checked = settings.isHapticEnabled,
                                    onCheckedChange = viewModel::toggleHaptic
                                )
                            }
                        }
                    }
                }

                // Start per-level via the card button above
            }
        }
    }
}

@Composable
private fun DifficultyCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    info: String,
    selected: Boolean,
    backgroundRes: Int,
    onPlay: () -> Unit
) {
    val borderColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = backgroundRes),
                contentDescription = null,
                modifier = Modifier
                    .matchParentSize(),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.padding(start = 8.dp))
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.75f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = subtitle,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSecondary
                    )
                }
                Box(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = info,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onTertiary
                    )
                }

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Button(onClick = onPlay) {
                        Text(text = "START")
                    }
                }
            }
        }
    }
}

private fun getCategoryDifficultyImageRes(category: CategoryType, difficulty: Difficulty): Int {
    return when (category) {
        CategoryType.ROMAN -> when (difficulty) {
            Difficulty.EASY -> R.drawable.roman_el_jem
            Difficulty.MEDIUM -> R.drawable.roman_baths_antoninus
            Difficulty.HARD -> R.drawable.roman_dougga
        }
        CategoryType.ISLAMIC -> when (difficulty) {
            Difficulty.EASY -> R.drawable.kairouan_medina
            Difficulty.MEDIUM -> R.drawable.zitouna_mosque
            Difficulty.HARD -> R.drawable.sidi_mahrez
        }
        CategoryType.PUNIC -> when (difficulty) {
            Difficulty.EASY -> R.drawable.punic_byrsa_hill
            Difficulty.MEDIUM -> R.drawable.punic_carthage_ports
            Difficulty.HARD -> R.drawable.punic_kerkouane
        }
        CategoryType.MODERN -> when (difficulty) {
            Difficulty.EASY -> R.drawable.modern_avenue_bourguiba
            Difficulty.MEDIUM -> R.drawable.modern_city_of_culture
            Difficulty.HARD -> R.drawable.modern_tunis_clock_tower
        }
        CategoryType.NATURAL -> when (difficulty) {
            Difficulty.EASY -> R.drawable.natural_chott_el_jerid
            Difficulty.MEDIUM -> R.drawable.natural_ichkeul
            Difficulty.HARD -> R.drawable.natural_tabarka
        }
        CategoryType.CITIES -> when (difficulty) {
            Difficulty.EASY -> R.drawable.city_tunis
            Difficulty.MEDIUM -> R.drawable.city_sousse
            Difficulty.HARD -> R.drawable.city_tozeur
        }
    }
}

@Composable
private fun OptionToggle(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, fontSize = 9.sp, color = MaterialTheme.colorScheme.onSurface)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.scale(0.6f)
        )
    }
}
