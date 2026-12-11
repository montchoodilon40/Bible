package com.example.bible.model

import androidx.annotation.StringRes

/**
 * Modèle de données représentant un verset biblique.
 * Utilise des références de ressources (@StringRes) pour garantir la gestion i18n
 * et éviter tout texte codé en dur.
 */
data class Verse(
    val id: Int,
    @StringRes val bookResId: Int,
    @StringRes val referenceResId: Int,
    @StringRes val textResId: Int,
    @StringRes val translationResId: Int
)