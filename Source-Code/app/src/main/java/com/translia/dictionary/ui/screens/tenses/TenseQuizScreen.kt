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
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private data class McqQuestion(
    val category: String,
    val difficulty: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

private val mcqQuestions = listOf(
    // Easy
    McqQuestion(
        category = "Simple Present",
        difficulty = "Easy",
        question = "Which sentence is in the Simple Present tense?",
        options = listOf(
            "A. She is reading a book.",
            "B. She reads a book every day.",
            "C. She read a book yesterday.",
            "D. She will read a book tomorrow."
        ),
        correctIndex = 1
    ),
    McqQuestion(
        category = "Simple Past",
        difficulty = "Easy",
        question = "Complete the sentence: 'I ___ to school yesterday.'",
        options = listOf(
            "A. walk",
            "B. walks",
            "C. walked",
            "D. will walk"
        ),
        correctIndex = 2
    ),
    McqQuestion(
        category = "Simple Future",
        difficulty = "Easy",
        question = "Complete the sentence: 'She ___ you tomorrow.'",
        options = listOf(
            "A. will call",
            "B. called",
            "C. is calling",
            "D. calls"
        ),
        correctIndex = 0
    ),
    // Medium
    McqQuestion(
        category = "Past Continuous",
        difficulty = "Medium",
        question = "Complete the sentence: 'They ___ dinner when I arrived.'",
        options = listOf(
            "A. were having",
            "B. are having",
            "C. have",
            "D. will have"
        ),
        correctIndex = 0
    ),
    McqQuestion(
        category = "Present Perfect",
        difficulty = "Medium",
        question = "Choose the correct form: 'I ___ my keys. I cannot find them.'",
        options = listOf(
            "A. lose",
            "B. am losing",
            "C. have lost",
            "D. will lose"
        ),
        correctIndex = 2
    ),
    McqQuestion(
        category = "Future Continuous",
        difficulty = "Medium",
        question = "Which sentence uses the Future Continuous tense?",
        options = listOf(
            "A. I will finish the work.",
            "B. I am finishing the work.",
            "C. I have finished the work.",
            "D. I will be finishing the work at 5 PM."
        ),
        correctIndex = 3
    ),
    // Hard
    McqQuestion(
        category = "Past Perfect",
        difficulty = "Hard",
        question = "Complete the sentence: 'The train ___ before we reached the station.'",
        options = listOf(
            "A. had left",
            "B. has left",
            "C. is leaving",
            "D. will leave"
        ),
        correctIndex = 0
    ),
    McqQuestion(
        category = "Present Perfect Continuous",
        difficulty = "Hard",
        question = "Choose the correct option: 'It ___ since morning.'",
        options = listOf(
            "A. is raining",
            "B. has been raining",
            "C. rained",
            "D. will rain"
        ),
        correctIndex = 1
    ),
    McqQuestion(
        category = "Future Perfect Continuous",
        difficulty = "Hard",
        question = "Complete: 'By next year, she ___ here for ten years.'",
        options = listOf(
            "A. will work",
            "B. is working",
            "C. will have been working",
            "D. has worked"
        ),
        correctIndex = 2
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TenseQuizScreen(
    onBack: () -> Unit
) {
    var selectedDifficulty by remember { mutableStateOf("All") }
    fun questionsFor(difficulty: String): List<McqQuestion> {
        val pool = if (difficulty == "All") mcqQuestions else mcqQuestions.filter { it.difficulty == difficulty }
        return pool.shuffled()
    }
    var quizQuestions by remember { mutableStateOf(questionsFor("All")) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var selectedAnswers by remember { mutableStateOf<List<Int>>(emptyList()) }
    var score by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var timerEnabled by remember { mutableStateOf(true) }
    var remainingSeconds by remember { mutableIntStateOf(60) }

    LaunchedEffect(timerEnabled, isFinished, quizQuestions) {
        if (timerEnabled && !isFinished) {
            while (remainingSeconds > 0 && !isFinished) {
                delay(1000L)
                remainingSeconds--
            }
            if (remainingSeconds == 0) {
                isFinished = true
            }
        }
    }

    val currentQuestion = quizQuestions[currentIndex]

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tense MCQ Quiz",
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
                            text = "Quiz Complete!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Marks: $score / ${quizQuestions.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        quizQuestions.forEachIndexed { index, q ->
                            val userChoice = selectedAnswers.getOrNull(index)
                            val isRight = userChoice == q.correctIndex
                            Text(
                                text = "${index + 1}. ${q.question}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (userChoice != null) {
                                Text(
                                    text = "Your answer: ${q.options[userChoice]}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isRight) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                )
                            }
                            Text(
                                text = "Correct answer: ${q.options[q.correctIndex]}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                quizQuestions = questionsFor(selectedDifficulty)
                                currentIndex = 0
                                selectedOption = null
                                selectedAnswers = emptyList()
                                score = 0
                                remainingSeconds = 60
                                isFinished = false
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = "Retake Quiz",
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("All", "Easy", "Medium", "Hard").forEach { diff ->
                        FilterChip(
                            selected = selectedDifficulty == diff,
                            onClick = {
                                selectedDifficulty = diff
                                quizQuestions = questionsFor(diff)
                                currentIndex = 0
                                selectedOption = null
                                selectedAnswers = emptyList()
                                score = 0
                                remainingSeconds = 60
                                isFinished = false
                            },
                            label = { Text(diff) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Timer (60s)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (timerEnabled) {
                            Text(
                                text = "${remainingSeconds}s  ",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (remainingSeconds <= 10) {
                                    MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.primary
                                }
                            )
                        }
                        Switch(
                            checked = timerEnabled,
                            onCheckedChange = { enabled ->
                                timerEnabled = enabled
                                if (enabled && remainingSeconds == 0) {
                                    remainingSeconds = 60
                                }
                            }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Question ${currentIndex + 1} of ${quizQuestions.size}",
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
                    progress = { (currentIndex + 1).toFloat() / quizQuestions.size },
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
                                text = currentQuestion.category,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = currentQuestion.question,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        currentQuestion.options.forEachIndexed { index, option ->
                            val isSelected = selectedOption == index
                            val isCorrect = index == currentQuestion.correctIndex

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
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = {
                                    selectedAnswers = selectedAnswers + (selectedOption ?: -1)
                                    if (currentIndex + 1 < quizQuestions.size) {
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
                                    text = if (currentIndex + 1 < quizQuestions.size) "Next Question" else "See Results",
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
