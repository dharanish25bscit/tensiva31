package com.translia.dictionary.ui.screens.tenses

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class TenseMatchSet(
    val id: Int,
    val tenseName: String,
    val rule: String,
    val example: String
)

private val matchSets = listOf(
    TenseMatchSet(
        id = 0,
        tenseName = "Simple Present",
        rule = "Subject + Base Verb (+ s/es)",
        example = "She reads a book every day."
    ),
    TenseMatchSet(
        id = 1,
        tenseName = "Present Continuous",
        rule = "Subject + am/is/are + Verb-ing",
        example = "They are playing in the park."
    ),
    TenseMatchSet(
        id = 2,
        tenseName = "Simple Past",
        rule = "Subject + Past Verb (V2)",
        example = "I visited my grandparents yesterday."
    ),
    TenseMatchSet(
        id = 3,
        tenseName = "Simple Future",
        rule = "Subject + will + Base Verb",
        example = "I will call you tomorrow."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TenseMatchingScreen(
    onBack: () -> Unit
) {
    val shuffledRules = remember { matchSets.shuffled() }
    val shuffledExamples = remember { matchSets.shuffled() }

    var selectedTenseId by remember { mutableStateOf<Int?>(null) }
    var selectedRuleId by remember { mutableStateOf<Int?>(null) }
    val matchedIds = remember { mutableStateMapOf<Int, Boolean>() }
    var attempts by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf<String?>(null) }

    fun tryMatch(tenseId: Int?, ruleId: Int?, exampleId: Int?) {
        if (tenseId != null && ruleId != null && exampleId != null) {
            attempts++
            if (tenseId == ruleId && ruleId == exampleId) {
                matchedIds[tenseId] = true
                feedback = "Great match! ${matchSets[tenseId].tenseName} paired correctly."
                selectedTenseId = null
                selectedRuleId = null
            } else {
                feedback = "Not quite — check the tense name, rule, and example again."
                selectedTenseId = null
                selectedRuleId = null
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tense Matching Activity",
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Matched: ${matchedIds.size} / ${matchSets.size}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Attempts: $attempts",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = "Tap a Tense Name, then its Rule, then its Example to match all 4.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (feedback != null) {
                ElevatedCard(
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = feedback!!,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Text(
                text = "1. Tense Names",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            matchSets.forEach { item ->
                val isMatched = matchedIds.containsKey(item.id)
                val isSelected = selectedTenseId == item.id
                MatchOptionCard(
                    text = item.tenseName,
                    isSelected = isSelected,
                    isMatched = isMatched,
                    onClick = {
                        if (!isMatched) {
                            selectedTenseId = item.id
                        }
                    }
                )
            }

            Text(
                text = "2. Rules / Structures",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            shuffledRules.forEach { item ->
                val isMatched = matchedIds.containsKey(item.id)
                val isSelected = selectedRuleId == item.id
                MatchOptionCard(
                    text = item.rule,
                    isSelected = isSelected,
                    isMatched = isMatched,
                    onClick = {
                        if (!isMatched) {
                            selectedRuleId = item.id
                        }
                    }
                )
            }

            Text(
                text = "3. Examples",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            shuffledExamples.forEach { item ->
                val isMatched = matchedIds.containsKey(item.id)
                MatchOptionCard(
                    text = item.example,
                    isSelected = false,
                    isMatched = isMatched,
                    onClick = {
                        if (!isMatched) {
                            tryMatch(selectedTenseId, selectedRuleId, item.id)
                        }
                    }
                )
            }

            if (matchedIds.size == matchSets.size) {
                Spacer(modifier = Modifier.height(6.dp))
                Button(
                    onClick = {
                        matchedIds.clear()
                        selectedTenseId = null
                        selectedRuleId = null
                        attempts = 0
                        feedback = null
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = "Play Again",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun MatchOptionCard(
    text: String,
    isSelected: Boolean,
    isMatched: Boolean,
    onClick: () -> Unit
) {
    val borderColor = when {
        isMatched -> MaterialTheme.colorScheme.primary
        isSelected -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.outlineVariant
    }
    val containerColor = when {
        isMatched -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
        isSelected -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)
        else -> MaterialTheme.colorScheme.surface
    }

    OutlinedCard(
        onClick = onClick,
        enabled = !isMatched,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, borderColor),
        colors = CardDefaults.outlinedCardColors(containerColor = containerColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isSelected || isMatched) FontWeight.SemiBold else FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        )
    }
}
