@file:OptIn(ExperimentalMaterial3Api::class)

package com.nallanudi.app.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nallanudi.app.data.model.Subject
import com.nallanudi.app.data.model.Term
import com.nallanudi.app.ui.theme.*
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermCard(
    term: Term,
    onSpeakClick: (String) -> Unit,
    onSaveClick: (Term) -> Unit,
    onClick: (Term) -> Unit,
    modifier: Modifier = Modifier
) {
    val subjectColor = when (term.subject) {
        "SCIENCE"  -> ScienceBlue
        "MATH"     -> MathGreen
        "COMMERCE" -> CommercePurple
        else       -> SaffronDeep
    }
    val subjectLabel = when (term.subject) {
        "SCIENCE"  -> "ವಿಜ್ಞಾನ"
        "MATH"     -> "ಗಣಿತ"
        "COMMERCE" -> "ವಾಣಿಜ್ಯ"
        else       -> ""
    }

    Card(
        onClick = { onClick(term) },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp, pressedElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = term.englishWord,
                            style = MaterialTheme.typography.headlineSmall,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        if (term.phonetic.isNotBlank()) {
                            Text(
                                text = "[${term.phonetic}]",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = term.kannadaWord,
                        style = MaterialTheme.typography.titleMedium,
                        color = subjectColor,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 17.sp
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(
                        onClick = { onSpeakClick(term.englishWord) },
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(SaffronDeep.copy(alpha = 0.10f))
                    ) {
                        Icon(Icons.Filled.VolumeUp, contentDescription = "Pronounce", tint = SaffronDeep, modifier = Modifier.size(20.dp))
                    }
                    IconButton(
                        onClick = { onSaveClick(term) },
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(if (term.isSaved) KannadaGold.copy(0.15f) else Color.Transparent)
                    ) {
                        Icon(
                            if (term.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Save",
                            tint = if (term.isSaved) KannadaGold else TextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = term.kannadaExplanation,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Outlined.Lightbulb, contentDescription = null, tint = KannadaGold, modifier = Modifier.size(14.dp))
                    Text(
                        text = term.example,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth(0.75f)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = subjectColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = subjectLabel,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = subjectColor,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun SubjectFilterChips(
    selectedSubject: Subject,
    onSubjectSelected: (Subject) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Subject.values().forEach { subject ->
            val isSelected = selectedSubject == subject
            val chipColor = when (subject) {
                Subject.ALL      -> SaffronDeep
                Subject.SCIENCE  -> ScienceBlue
                Subject.MATH     -> MathGreen
                Subject.COMMERCE -> CommercePurple
            }
            FilterChip(
                selected = isSelected,
                onClick  = { onSubjectSelected(subject) },
                label = {
                    Text(
                        text = subject.kannadaName,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = chipColor,
                    selectedLabelColor     = Color.White,
                    containerColor         = chipColor.copy(alpha = 0.10f),
                    labelColor             = chipColor
                ),
                border = FilterChipDefaults.filterChipBorder(
                    selectedBorderColor = chipColor,
                    borderColor = chipColor.copy(0.3f),
                    borderWidth = 1.dp,
                    selectedBorderWidth = 1.dp
                )
            )
        }
    }
}

@Composable
fun WordOfDayBanner(
    term: Term?,
    onSpeakClick: (String) -> Unit,
    onRefresh: () -> Unit
) {
    if (term == null) return
    val subjectColor = when (term.subject) {
        "SCIENCE"  -> ScienceBlue
        "MATH"     -> MathGreen
        "COMMERCE" -> CommercePurple
        else       -> SaffronDeep
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(SaffronDeep, SaffronLight, KannadaGold)
                    )
                )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Filled.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Text("ಇಂದಿನ ಶಬ್ದ", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(0.9f), fontWeight = FontWeight.SemiBold)
                    }
                    IconButton(onClick = onRefresh, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Refresh", tint = Color.White.copy(0.85f), modifier = Modifier.size(18.dp))
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(term.englishWord, style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.ExtraBold)
                Text(term.kannadaWord, style = MaterialTheme.typography.titleLarge, color = Color.White.copy(0.9f), fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                Spacer(Modifier.height(6.dp))
                Text(term.kannadaExplanation, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(0.85f), maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ElevatedButton(
                        onClick = { onSpeakClick(term.englishWord) },
                        colors = ButtonDefaults.elevatedButtonColors(containerColor = Color.White, contentColor = SaffronDeep),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("ಉಚ್ಚಾರ ಕೇಳಿ", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyState(message: String, subtitle: String = "") {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🔍", fontSize = 48.sp)
        Spacer(Modifier.height(16.dp))
        Text(message, style = MaterialTheme.typography.titleMedium, color = TextSecondary, fontWeight = FontWeight.Medium)
        if (subtitle.isNotBlank()) {
            Spacer(Modifier.height(4.dp))
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary.copy(0.7f))
        }
    }
}
