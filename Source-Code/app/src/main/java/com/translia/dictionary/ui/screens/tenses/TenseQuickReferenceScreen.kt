package com.translia.dictionary.ui.screens.tenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class TenseReferenceItem(
    val name: String,
    val structure: String,
    val example: String
)

private val presentRefs = listOf(
    TenseReferenceItem("1. Simple Present", "Subject + Base Verb (+ s/es)", "She reads every day."),
    TenseReferenceItem("2. Present Continuous", "Subject + am/is/are + Verb-ing", "She is reading now."),
    TenseReferenceItem("3. Present Perfect", "Subject + have/has + V3", "She has read the book."),
    TenseReferenceItem("4. Present Perfect Continuous", "Subject + have/has + been + Verb-ing", "She has been reading for an hour.")
)

private val pastRefs = listOf(
    TenseReferenceItem("5. Simple Past", "Subject + Past Verb (V2)", "She read yesterday."),
    TenseReferenceItem("6. Past Continuous", "Subject + was/were + Verb-ing", "She was reading at 8 PM."),
    TenseReferenceItem("7. Past Perfect", "Subject + had + V3", "She had read it before class."),
    TenseReferenceItem("8. Past Perfect Continuous", "Subject + had + been + Verb-ing", "She had been reading all evening.")
)

private val futureRefs = listOf(
    TenseReferenceItem("9. Simple Future", "Subject + will + Base Verb", "She will read tomorrow."),
    TenseReferenceItem("10. Future Continuous", "Subject + will be + Verb-ing", "She will be reading at 8 PM."),
    TenseReferenceItem("11. Future Perfect", "Subject + will have + V3", "She will have read it by Friday."),
    TenseReferenceItem("12. Future Perfect Continuous", "Subject + will have been + Verb-ing", "She will have been reading for two hours.")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TenseQuickReferenceScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "12 Tenses Quick Reference",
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
            ReferenceGroupCard(title = "Present Tenses", items = presentRefs)
            ReferenceGroupCard(title = "Past Tenses", items = pastRefs)
            ReferenceGroupCard(title = "Future Tenses", items = futureRefs)
        }
    }
}

@Composable
private fun ReferenceGroupCard(
    title: String,
    items: List<TenseReferenceItem>
) {
    ElevatedCard(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            items.forEach { item ->
                Column {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = item.structure,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "e.g. ${item.example}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
