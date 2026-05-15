package com.nallanudi.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nallanudi.app.data.model.Term
import com.nallanudi.app.ui.theme.*
import com.nallanudi.app.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermDetailScreen(
    term: Term,
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val savedTerms by viewModel.savedTerms.collectAsState()
    val isSaved = savedTerms.any { it.id == term.id && it.isSaved }

    val subjectColor = when (term.subject) {
        "SCIENCE" -> ScienceBlue
        "MATH" -> MathGreen
        "COMMERCE" -> CommercePurple
        else -> SaffronDeep
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleSaved(term) }) {
                        Icon(
                            if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Save",
                            tint = if (isSaved) KannadaGold else Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = SoftCream
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
        ) {

            // Kannada Word Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = subjectColor.copy(0.08f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(term.kannadaWord, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }

                    // ✅ FIXED HERE
                    IconButton(
                        onClick = { viewModel.speakWord(term.englishWord) },
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(subjectColor)
                    ) {
                        Icon(Icons.Filled.VolumeUp, null, tint = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Explanation Card
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Explanation", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(term.kannadaExplanation)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Example Card
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Example", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(term.example)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Pronounce Button
            ElevatedButton(
                // ✅ FIXED HERE ALSO
                onClick = { viewModel.speakWord(term.englishWord) }
            ) {
                Text("Speak Word")
            }
        }
    }
}