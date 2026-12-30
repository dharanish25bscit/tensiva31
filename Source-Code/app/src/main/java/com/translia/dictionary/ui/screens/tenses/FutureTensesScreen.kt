package com.translia.dictionary.ui.screens.tenses

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Loop
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Update
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translia.dictionary.ui.theme.GoldenYellowSecondary
import com.translia.dictionary.ui.theme.SageGreenTertiary
import com.translia.dictionary.ui.theme.TerracottaPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FutureTensesScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Future Tenses",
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
            FutureTenseCard(
                title = "1. Simple Future",
                definition = "Describes predictions, promises, and actions that will happen in the future.",
                formula = "Subject + will + Base Verb",
                rules = listOf(
                    "Use 'will' for all subjects followed by the base verb.",
                    "Use 'will not' (won't) for negative sentences."
                ),
                icon = Icons.Outlined.Update,
                accentColor = TerracottaPrimary,
                examples = listOf(
                    "I will call you tomorrow.",
                    "She will start her new job next week.",
                    "It will rain later today."
                )
            )

            FutureTenseCard(
                title = "2. Future Continuous",
                definition = "Describes an ongoing action that will be happening at a specific time in the future.",
                formula = "Subject + will be + Verb-ing",
                rules = listOf(
                    "Use 'will be' for all subjects.",
                    "Always add -ing to the main verb."
                ),
                icon = Icons.Outlined.PlayCircle,
                accentColor = SageGreenTertiary,
                examples = listOf(
                    "I will be studying at 8 PM tonight.",
                    "They will be traveling to Coimbatore tomorrow.",
                    "She will be working from home next Monday."
                )
            )

            FutureTenseCard(
                title = "3. Future Perfect",
                definition = "Describes an action that will be completed before a specific time in the future.",
                formula = "Subject + will have + Past Participle (V3)",
                rules = listOf(
                    "Use 'will have' for all subjects.",
                    "Use the past participle (V3) form of the verb."
                ),
                icon = Icons.Outlined.CheckCircle,
                accentColor = GoldenYellowSecondary,
                examples = listOf(
                    "I will have finished this project by Friday.",
                    "She will have graduated by next year.",
                    "They will have arrived before noon."
                )
            )

            FutureTenseCard(
                title = "4. Future Perfect Continuous",
                definition = "Describes an ongoing action that will continue up until a specific point in the future.",
                formula = "Subject + will have been + Verb-ing",
                rules = listOf(
                    "Use 'will have been' for all subjects followed by Verb-ing.",
                    "Often used with 'for' (duration) and 'by' (future point)."
                ),
                icon = Icons.Outlined.Loop,
                accentColor = TerracottaPrimary,
                examples = listOf(
                    "I will have been living here for five years next month.",
                    "She will have been teaching for a decade by 2027.",
                    "They will have been waiting for two hours by 6 PM."
                )
            )
        }
    }
}

@Composable
private fun FutureTenseCard(
    title: String,
    definition: String,
    formula: String,
    rules: List<String>,
    icon: ImageVector,
    accentColor: Color,
    examples: List<String>
) {
    ElevatedCard(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accentColor.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = accentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Definition:",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = definition,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = accentColor.copy(alpha = 0.12f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Structure: $formula",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Rules:",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            rules.forEach { rule ->
                Text(
                    text = "• $rule",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Examples:",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            examples.forEach { example ->
                Text(
                    text = "• $example",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
    }
}
