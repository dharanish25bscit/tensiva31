package com.translia.dictionary.ui.screens.assistant

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

private fun generateGrammarReply(input: String): String {
    val q = input.trim().lowercase()
    return when {
        "didn't went" in q || "did not went" in q ->
            "Mistake spotted: After 'didn't' (did not), always use the base verb, not the past form.\nCorrection: Use 'didn't go' instead of 'didn't went'."
        "have saw" in q || "has saw" in q ->
            "Mistake spotted: Present Perfect requires the past participle (V3), not V2.\nCorrection: Use 'have seen' / 'has seen' instead of 'have saw'."
        "she go" in q || "he go" in q ->
            "Mistake spotted: In Simple Present, singular third-person subjects (he/she/it) need -s or -es.\nCorrection: Use 'she goes' or 'he goes'."
        "we was" in q || "they was" in q ->
            "Mistake spotted: Plural subjects ('we', 'they') take 'were' in Past Continuous.\nCorrection: Use 'we were' or 'they were'."
        "will arrives" in q || "will goes" in q ->
            "Mistake spotted: After 'will', always use the base verb without -s.\nCorrection: Use 'will arrive' or 'will go'."
        "simple present" in q ->
            "Simple Present Rule:\n• Structure: Subject + Base Verb (+ s/es)\n• Use for habits, daily routines, and facts.\n• Example: 'She reads every morning.'"
        "present continuous" in q ->
            "Present Continuous Rule:\n• Structure: Subject + am/is/are + Verb-ing\n• Use for actions happening right now.\n• Example: 'They are studying now.'"
        "present perfect" in q ->
            "Present Perfect Rule:\n• Structure: Subject + have/has + Past Participle (V3)\n• Use for past actions with a present result.\n• Example: 'I have finished my work.'"
        "past" in q ->
            "Past Tense Tip:\n• Simple Past uses V2 (e.g., 'went', 'played').\n• Past Continuous uses was/were + Verb-ing.\n• Past Perfect uses had + V3."
        "future" in q ->
            "Future Tense Tip:\n• Simple Future uses will + base verb.\n• Future Continuous uses will be + Verb-ing.\n• Future Perfect uses will have + V3."
        else ->
            "Great question! For tense accuracy, check:\n1. Time marker (yesterday -> Past, every day -> Simple Present, tomorrow -> Future)\n2. Helping verb (do/does/did, am/is/are, have/has, will)\n3. Main verb form (V1, V2, V3, or Verb-ing).\n\nTry pasting a sentence like \"She go to school\" or asking about any tense!"
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun GrammarAssistantScreen(
    onBack: () -> Unit
) {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                text = "Hi! I'm your Tensiva AI Grammar Assistant. Ask me about any tense rule or paste a sentence to check for tense mistakes.",
                isUser = false
            )
        )
    }
    var input by remember { mutableStateOf("") }

    fun sendMessage(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        messages.add(ChatMessage(trimmed, isUser = true))
        messages.add(ChatMessage(generateGrammarReply(trimmed), isUser = false))
        input = ""
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "AI Grammar Assistant",
                            fontWeight = FontWeight.Bold
                        )
                    }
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
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf(
                    "Simple Present rule",
                    "Check: She go to school",
                    "Check: I have saw it"
                ).forEach { prompt ->
                    AssistChip(
                        onClick = { sendMessage(prompt) },
                        label = { Text(prompt) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            color = if (msg.isUser) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth(0.85f)
                        ) {
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (msg.isUser) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            ElevatedCard(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        placeholder = { Text("Ask a grammar question or paste a sentence...") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = { sendMessage(input) },
                        enabled = input.trim().isNotEmpty()
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = "Send",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
