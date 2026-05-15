package com.nallanudi.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nallanudi.app.data.model.Term
import com.nallanudi.app.ui.components.TermCard
import com.nallanudi.app.viewmodel.MainViewModel

@Composable
fun MyListScreen(
    viewModel: MainViewModel,
    onTermClick: (Term) -> Unit
) {
    val savedTerms by viewModel.savedTerms.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("My Saved Words", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        if (savedTerms.isEmpty()) {
            Text("No saved words yet")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // 🔥 IMPORTANT: use items(list) not items(size)
                items(savedTerms) { term ->
                    TermCard(
                        term = term,
                        onSpeakClick = { viewModel.speakWord(it) },
                        onSaveClick = { viewModel.toggleSaved(term) },
                        onClick = onTermClick
                    )
                }
            }
        }
    }
}