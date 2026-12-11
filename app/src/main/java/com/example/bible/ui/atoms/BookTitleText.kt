package com.example.bible.ui.atoms

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.bible.ui.theme.BibleTheme

/**
 * Atom affichant le titre du livre (ex. "Jérémie").
 */
@Composable
fun BookTitleText(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun BookTitleTextPreview() {
    BibleTheme {
        BookTitleText(title = "Jérémie")
    }
}