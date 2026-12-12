package com.example.bible.ui.molecules

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bible.R
import com.example.bible.ui.atoms.ActionIconAtom
import com.example.bible.ui.theme.BibleTheme

/**
 * Molécule regroupant les actions sur un verset : Favori, Partager, Copier.
 * Utilise deux variantes de la hiérarchie de boutons Material 3 (IconButton via ActionIconAtom et OutlinedButton textuel).
 * Composant Stateless.
 */
@Composable
fun VerseActionsRow(
    isBookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bookmarkIcon = if (isBookmarked) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder
    val bookmarkDesc = if (isBookmarked) {
        stringResource(R.string.action_unbookmark_desc)
    } else {
        stringResource(R.string.action_bookmark_desc)
    }
    val bookmarkTint = if (isBookmarked) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Variante 1 M3 : IconButton d'action Favori
        ActionIconAtom(
            icon = bookmarkIcon,
            contentDescription = bookmarkDesc,
            onClick = onBookmarkClick,
            tint = bookmarkTint
        )

        // Variante 1 M3 : IconButton d'action Partager
        ActionIconAtom(
            icon = Icons.Default.Share,
            contentDescription = stringResource(R.string.action_share_desc),
            onClick = onShareClick,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Espacement / poussée vers la droite via Modifier.weight(1f)
        Spacer(modifier = Modifier.weight(1f))

        // Variante 2 M3 : OutlinedButton avec label textuel pour Copier
        OutlinedButton(
            onClick = onCopyClick
        ) {
            Icon(
                imageVector = Icons.Default.ContentCopy,
                contentDescription = stringResource(R.string.action_copy_desc)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.action_copy_button_label),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VerseActionsRowPreview() {
    BibleTheme {
        VerseActionsRow(
            isBookmarked = true,
            onBookmarkClick = {},
            onShareClick = {},
            onCopyClick = {}
        )
    }
}