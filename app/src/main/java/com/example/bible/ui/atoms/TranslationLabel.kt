package com.example.bible.ui.atoms

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.bible.ui.theme.BibleTheme

/**
 * Atom affichant le nom de la traduction (ex. "Louis Segond 1910").
 */
@Composable
fun TranslationLabel(
    translation: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = translation,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun TranslationLabelPreview() {
    BibleTheme {
        TranslationLabel(translation = "Louis Segond 1910")
    }
}