package com.example.bible

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.bible.model.Verse
import com.example.bible.model.sampleVerses
import com.example.bible.ui.screens.BibleReadingScreen
import com.example.bible.ui.theme.BibleTheme

/**
 * Activité principale de l'application Bible.
 * Seul endroit détenant l'état mutable de l'application et gérant les effets de bord (Intents, Presse-papier, Toasts).
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BibleTheme {
                // État réactif conservé même lors des rotations d'écran (rememberSaveable)
                var bookmarkedIds by rememberSaveable { mutableStateOf(setOf<Int>()) }

                BibleReadingScreen(
                    verses = sampleVerses,
                    bookmarkedIds = bookmarkedIds,
                    onBookmarkClick = { verse ->
                        bookmarkedIds = if (bookmarkedIds.contains(verse.id)) {
                            bookmarkedIds - verse.id
                        } else {
                            bookmarkedIds + verse.id
                        }
                    },
                    onShareClick = { verse ->
                        shareVerse(verse)
                    },
                    onCopyClick = { verse ->
                        copyVerseToClipboard(verse)
                    }
                )
            }
        }
    }

    /**
     * Partage les informations du verset via un Intent d'action ACTION_SEND.
     */
    private fun shareVerse(verse: Verse) {
        val book = getString(verse.bookResId)
        val ref = getString(verse.referenceResId)
        val text = getString(verse.textResId)
        val shareText = "$book $ref : $text"

        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }
        val chooser = Intent.createChooser(sendIntent, getString(R.string.share_chooser_title))
        startActivity(chooser)
    }

    /**
     * Copie le texte du verset dans le presse-papier système et affiche un Toast de confirmation.
     */
    private fun copyVerseToClipboard(verse: Verse) {
        val book = getString(verse.bookResId)
        val ref = getString(verse.referenceResId)
        val text = getString(verse.textResId)
        val copyText = "$book $ref : $text"

        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(getString(R.string.app_name), copyText)
        clipboard.setPrimaryClip(clip)

        Toast.makeText(
            this,
            getString(R.string.copy_toast_message),
            Toast.LENGTH_SHORT
        ).show()
    }
}