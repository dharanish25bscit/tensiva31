package com.translia.dictionary.ui.screens.tenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class ErrorCorrectionItem(
    val tenseLabel: String,
    val incorrectSentence: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

private val errorCorrectionItems = listOf(
    ErrorCorrectionItem(
        tenseLabel = "Simple Present",
        incorrectSentence = "She go to the library every evening.",
        options = listOf(
            "She goes to the library every evening.",
            "She going to the library every evening.",
            "She gone to the library every evening."
        ),
        correctIndex = 0,
        explanation = "In Simple Present, singular third-person subjects ('She') take '-es' -> 'goes'."
    ),
    ErrorCorrectionItem(
        tenseLabel = "Simple Past",
        incorrectSentence = "They didn't went to the meeting yesterday.",
        options = listOf(
            "They didn't goes to the meeting yesterday.",
            "They didn't go to the meeting yesterday.",
            "They didn't going to the meeting yesterday."
        ),
        correctIndex = 1,
        explanation = "After 'didn't' (did not), always use the base form of the verb ('go', not 'went')."
    ),
    ErrorCorrectionItem(
        tenseLabel = "Present Perfect",
        incorrectSentence = "I have saw that movie twice.",
        options = listOf(
            "I have seeing that movie twice.",
            "I have see that movie twice.",
            "I have seen that movie twice."
        ),
        correctIndex = 2,
        explanation = "Present Perfect uses 'have/has + past participle (V3)'. The V3 of 'see' is 'seen'."
    ),
    ErrorCorrectionItem(
        tenseLabel = "Past Continuous",
        incorrectSentence = "We was watching TV when the lights went out.",
        options = listOf(
            "We were watching TV when the lights went out.",
            "We are watching TV when the lights went out.",
            "We been watching TV when the lights went out."
        ),
        correctIndex = 0,
        explanation = "Plural subject 'We' takes 'were' (not 'was') in Past Continuous."
    ),
    ErrorCorrectionItem(
        tenseLabel = "Simple Future",
        incorrectSentence = "He will arrives at 9 AM tomorrow.",
        options = listOf(
            "He will arrived at 9 AM tomorrow.",
            "He will arrive at 9 AM tomorrow.",
            "He will arriving at 9 AM tomorrow."
        ),
        correctIndex = 1,
        explanation = "After 'will', always use the base form of the verb ('arrive', not 'arrives')."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TenseErrorCorrectionScreen(
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    val item = errorCorrectionItems[currentIndex]

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Fix Tense Mistakes",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (isFinished) {
                ElevatedCard(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = "Exercise Complete!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "You fixed $score out of ${errorCorrectionItems.size} sentences.",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = {
                                currentIndex = 0
                                selectedOption = null
                                score = 0
                                isFinished = false
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = "Practice Again",
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Sentence ${currentIndex + 1} of ${errorCorrectionItems.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Score: $score",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / errorCorrectionItems.size },
                    modifier = Modifier.fillMaxWidth()
                )

                ElevatedCard(
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = item.tenseLabel,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Spot & fix the tense mistake:",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = item.incorrectSentence,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Choose the corrected sentence:",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        item.options.forEachIndexed { index, option ->
                            val isSelected = selectedOption == index
                            val isCorrect = index == item.correctIndex

                            OutlinedButton(
                                onClick = {
                                    if (selectedOption == null) {
                                        selectedOption = index
                                        if (isCorrect) score++
                                    }
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Text(
                                    text = option,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = when {
                                        selectedOption == null -> MaterialTheme.colorScheme.onSurface
                                        isCorrect -> MaterialTheme.colorScheme.primary
                                        isSelected -> MaterialTheme.colorScheme.error
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }

                        if (selectedOption != null) {
                            Spacer(modifier = Modifier.height(12.dp))
                            ElevatedCard(
                                colors = CardDefaults.elevatedCardColors(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = item.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(
                                onClick = {
                                    if (currentIndex + 1 < errorCorrectionItems.size) {
                                        currentIndex++
                                        selectedOption = null
                                    } else {
                                        isFinished = true
                                    }
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Text(
                                    text = if (currentIndex + 1 < errorCorrectionItems.size) "Next Sentence" else "Finish",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
