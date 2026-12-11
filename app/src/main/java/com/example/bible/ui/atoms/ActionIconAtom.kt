package com.example.bible.ui.atoms

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.example.bible.ui.theme.BibleTheme

/**
 * Atom d'icône d'action réutilisable avec accessibilité (contentDescription obligatoire).
 */
@Composable
fun ActionIconAtom(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.primary
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ActionIconAtomPreview() {
    BibleTheme {
        ActionIconAtom(
            icon = Icons.Default.Bookmark,
            contentDescription = "Ajouter aux favoris",
            onClick = {}
        )
    }
}