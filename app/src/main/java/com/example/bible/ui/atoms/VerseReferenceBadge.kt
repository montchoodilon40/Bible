package com.example.bible.ui.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bible.ui.theme.BibleTheme

/**
 * Badge affichant la référence numérique du verset (ex. "7:7").
 *
 * Ordre de chaînage des Modifier :
 * 1. padding : marge externe autour du composant.
 * 2. background : couleur de fond appliquée à la zone courante.
 * 3. clip : découpe la forme (RoundedCornerShape) sur le fond.
 * 4. border : applique la bordure autour de la forme découpée.
 * 5. clickable : zone d'interaction utilisateur cliquable.
 */
@Composable
fun VerseReferenceBadge(
    reference: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            // 1. padding (marge externe)
            .padding(2.dp)
            // 2. background (couleur du conteneur)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(8.dp)
            )
            // 3. clip (découpage arrondi)
            .clip(RoundedCornerShape(8.dp))
            // 4. border (bordure subtile)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                shape = RoundedCornerShape(8.dp)
            )
            // 5. clickable (zone cliquable pour l'interaction)
            .clickable { /* Action d'information sur le badge */ }
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = reference,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VerseReferenceBadgePreview() {
    BibleTheme {
        VerseReferenceBadge(reference = "7:7")
    }
}