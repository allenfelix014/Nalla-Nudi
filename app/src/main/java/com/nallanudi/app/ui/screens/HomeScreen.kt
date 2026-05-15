package com.nallanudi.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nallanudi.app.data.model.Term
import com.nallanudi.app.ui.components.*
import com.nallanudi.app.ui.theme.*
import com.nallanudi.app.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onTermClick: (Term) -> Unit
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()
    val results by viewModel.searchResults.collectAsState()
    val wordOfDay by viewModel.wordOfDay.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {

        // Header
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                "ನಲ್ಲ ನುಡಿ",
                style = MaterialTheme.typography.displayMedium,
                color = SaffronDeep,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 30.sp
            )
            Text(
                "ಇಂಗ್ಲಿಷ್ ತಾಂತ್ರಿಕ ಪದಗಳ ಕನ್ನಡ ಅರ್ಥಕೋಶ",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = viewModel::onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = {
                Text("Search term...", color = TextSecondary.copy(alpha = 0.6f))
            },
            leadingIcon = {
                Icon(Icons.Filled.Search, contentDescription = null)
            },
            trailingIcon = {
                if (searchQuery.isNotBlank()) {
                    IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear")
                    }
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SaffronDeep,
                unfocusedBorderColor = DividerColor,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            singleLine = true
        )

        // Categorization Chips
        SubjectFilterChips(
            selectedSubject = selectedSubject,
            onSubjectSelected = viewModel::onSubjectChange
        )

        Spacer(modifier = Modifier.height(4.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            if (searchQuery.isBlank()) {
                item {
                    wordOfDay?.let { term ->
                        WordOfDayBanner(
                            term = term,
                            onSpeakClick = { viewModel.speakWord(it) },
                            onRefresh = viewModel::refreshWordOfDay
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "All Terms",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            if (results.isEmpty() && searchQuery.isNotBlank()) {
                item {
                    EmptyState(
                        message = "No results for \"$searchQuery\"",
                        subtitle = "Try another word"
                    )
                }
            } else {
                items(results) { term ->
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