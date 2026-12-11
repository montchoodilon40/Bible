package com.example.bible.ui.atoms

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import com.example.bible.ui.theme.BibleTheme

/**
 * Atom affichant le texte principal du verset biblique.
 */
@Composable
fun VerseBodyText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        fontStyle = FontStyle.Normal,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun VerseBodyTextPreview() {
    BibleTheme {
        VerseBodyText(
            text = "Fixez vos demeures dans ce lieu, et je vous laisserai habiter dans ce pays que j'ai donné à vos pères."
        )
    }
}