package com.example.bible.ui.molecules

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bible.ui.atoms.BookTitleText
import com.example.bible.ui.atoms.TranslationLabel
import com.example.bible.ui.atoms.VerseReferenceBadge
import com.example.bible.ui.theme.BibleTheme

/**
 * Molécule d'en-tête pour un verset.
 * Regroupe le nom du livre, le badge de référence et la traduction.
 * Composant Stateless.
 */
@Composable
fun VerseHeaderMolecule(
    book: String,
    reference: String,
    translation: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            BookTitleText(title = book)
            TranslationLabel(translation = translation)
        }
        Spacer(modifier = Modifier.width(8.dp))
        VerseReferenceBadge(reference = reference)
    }
}

@Preview(showBackground = true)
@Composable
fun VerseHeaderMoleculePreview() {
    BibleTheme {
        VerseHeaderMolecule(
            book = "Jérémie",
            reference = "7:7",
            translation = "Louis Segond 1910"
        )
    }
}