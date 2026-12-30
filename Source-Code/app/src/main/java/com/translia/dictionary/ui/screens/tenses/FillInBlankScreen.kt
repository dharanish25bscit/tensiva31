package com.translia.dictionary.ui.screens.tenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

private data class FillInBlankItem(
    val tenseLabel: String,
    val sentence: String,
    val baseVerb: String,
    val expectedAnswer: String,
    val explanation: String
)

private val fillInBlankItems = listOf(
    FillInBlankItem(
        tenseLabel = "Simple Present",
        sentence = "He ___ (play) cricket every Sunday.",
        baseVerb = "play",
        expectedAnswer = "plays",
        explanation = "In Simple Present, add -s to 'play' for singular third-person 'He'."
    ),
    FillInBlankItem(
        tenseLabel = "Simple Past",
        sentence = "They ___ (go) to Chennai last week.",
        baseVerb = "go",
        expectedAnswer = "went",
        explanation = "'went' is the Simple Past (V2) form of 'go'."
    ),
    FillInBlankItem(
        tenseLabel = "Present Continuous",
        sentence = "I ___ (study) English right now.",
        baseVerb = "study",
        expectedAnswer = "am studying",
        explanation = "Use 'am + verb-ing' with 'I' for actions happening right now."
    ),
    FillInBlankItem(
        tenseLabel = "Simple Future",
        sentence = "She ___ (visit) her friend tomorrow.",
        baseVerb = "visit",
        expectedAnswer = "will visit",
        explanation = "Use 'will + base verb' for future actions."
    ),
    FillInBlankItem(
        tenseLabel = "Present Perfect",
        sentence = "We ___ (finish) our homework already.",
        baseVerb = "finish",
        expectedAnswer = "have finished",
        explanation = "Use 'have + past participle (finished)' with 'We' in Present Perfect."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FillInBlankScreen(
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var userAnswer by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    val item = fillInBlankItems[currentIndex]

    fun checkAnswer() {
        if (isChecked) return
        val normalized = userAnswer.trim().lowercase()
        isCorrect = normalized == item.expectedAnswer.lowercase()
        if (isCorrect) score++
        isChecked = true
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Fill in the Blank",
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
                .imePadding()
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
                            text = "Your Score: $score / ${fillInBlankItems.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = {
                                currentIndex = 0
                                userAnswer = ""
                                isChecked = false
                                isCorrect = false
                                score = 0
                                isFinished = false
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = "Try Again",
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
                        text = "Question ${currentIndex + 1} of ${fillInBlankItems.size}",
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
                    progress = { (currentIndex + 1).toFloat() / fillInBlankItems.size },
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

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = item.sentence,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = userAnswer,
                            onValueChange = { if (!isChecked) userAnswer = it },
                            label = { Text("Your Answer") },
                            placeholder = { Text("Type the correct verb form") },
                            singleLine = true,
                            enabled = !isChecked,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    focusManager.clearFocus()
                                    checkAnswer()
                                }
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        if (!isChecked) {
                            Button(
                                onClick = {
                                    focusManager.clearFocus()
                                    checkAnswer()
                                },
                                enabled = userAnswer.trim().isNotEmpty(),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Text(
                                    text = "Check Answer",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        } else {
                            ElevatedCard(
                                colors = CardDefaults.elevatedCardColors(
                                    containerColor = if (isCorrect) {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                    } else {
                                        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f)
                                    }
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = if (isCorrect) {
                                            "Correct!"
                                        } else {
                                            "Incorrect — Answer: ${item.expectedAnswer}"
                                        },
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCorrect) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.error
                                        }
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = item.explanation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(
                                onClick = {
                                    if (currentIndex + 1 < fillInBlankItems.size) {
                                        currentIndex++
                                        userAnswer = ""
                                        isChecked = false
                                        isCorrect = false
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
                                    text = if (currentIndex + 1 < fillInBlankItems.size) "Next Question" else "Finish",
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
