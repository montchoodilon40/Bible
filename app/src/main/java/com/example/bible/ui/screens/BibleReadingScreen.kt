package com.example.bible.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bible.R
import com.example.bible.model.Verse
import com.example.bible.model.sampleVerses
import com.example.bible.ui.components.VerseCard
import com.example.bible.ui.theme.BibleTheme

/**
 * Écran principal de lecture de la Bible.
 * Reçoit la liste des versets et l'état des favoris, et remonte les événements utilisateur (State Hoisting).
 * Composant Stateless.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleReadingScreen(
    verses: List<Verse>,
    bookmarkedIds: Set<Int>,
    onBookmarkClick: (Verse) -> Unit,
    onShareClick: (Verse) -> Unit,
    onCopyClick: (Verse) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_bar_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = verses,
                key = { verse -> verse.id }
            ) { verse ->
                val isBookmarked = bookmarkedIds.contains(verse.id)
                VerseCard(
                    verse = verse,
                    isBookmarked = isBookmarked,
                    onBookmarkClick = { onBookmarkClick(verse) },
                    onShareClick = { onShareClick(verse) },
                    onCopyClick = { onCopyClick(verse) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BibleReadingScreenPreview() {
    BibleTheme {
        BibleReadingScreen(
            verses = sampleVerses,
            bookmarkedIds = setOf(1, 3),
            onBookmarkClick = {},
            onShareClick = {},
            onCopyClick = {}
        )
    }
}