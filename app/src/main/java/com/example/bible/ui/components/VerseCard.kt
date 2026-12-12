package com.example.bible.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bible.R
import com.example.bible.model.Verse
import com.example.bible.ui.atoms.VerseBodyText
import com.example.bible.ui.molecules.VerseActionsRow
import com.example.bible.ui.molecules.VerseHeaderMolecule
import com.example.bible.ui.theme.BibleTheme

/**
 * Composant de carte réutilisable affichant un verset complet et ses actions.
 * Assemblage atomique : Column -> VerseHeaderMolecule -> Spacer -> VerseBodyText -> Spacer -> VerseActionsRow.
 * Composant Stateless.
 */
@Composable
fun VerseCard(
    verse: Verse,
    isBookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // 1. En-tête du verset (Livre, Traduction, Badge Référence)
            VerseHeaderMolecule(
                book = stringResource(verse.bookResId),
                reference = stringResource(verse.referenceResId),
                translation = stringResource(verse.translationResId)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 2. Corps du verset (Texte intégral)
            VerseBodyText(
                text = stringResource(verse.textResId)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 3. Rangée des actions (Favori, Partager, Copier)
            VerseActionsRow(
                isBookmarked = isBookmarked,
                onBookmarkClick = onBookmarkClick,
                onShareClick = onShareClick,
                onCopyClick = onCopyClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VerseCardPreview() {
    BibleTheme {
        VerseCard(
            verse = Verse(
                id = 1,
                bookResId = R.string.verse_jer_7_7_book,
                referenceResId = R.string.verse_jer_7_7_reference,
                textResId = R.string.verse_jer_7_7_text,
                translationResId = R.string.verse_jer_7_7_translation
            ),
            isBookmarked = true,
            onBookmarkClick = {},
            onShareClick = {},
            onCopyClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}