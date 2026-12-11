# Bible App - Étape 1 (TP Noté)

Application Android de lecture biblique moderne développée en **Kotlin** et **Jetpack Compose** avec **Material 3**, appliquant les principes de l'**Atomic Design** et de l'**Architecture Unidirectionnelle de Données (UDF / State Hoisting)**.

---

## 📖 Description de l'Étape 1
L'objectif de cette première étape est de remplacer l'affichage statique d'un seul verset par un écran de lecture dynamique capable d'afficher une liste de versets bibliques. L'interface repose sur une architecture atomique modulaire (Atoms, Molecules, Components, Screens) et intègre des fonctionnalités réactives telles que la mise en favoris, le partage via Intent Android et la copie dans le presse-papier avec confirmation Toast.

---

## 📁 Arborescence du Projet

```text
app/src/main/java/com/example/bible/
├── MainActivity.kt
├── model/
│   ├── Verse.kt
│   └── VerseRepository.kt
└── ui/
    ├── atoms/
    │   ├── ActionIconAtom.kt
    │   ├── BookTitleText.kt
    │   ├── TranslationLabel.kt
    │   ├── VerseBodyText.kt
    │   └── VerseReferenceBadge.kt
    ├── molecules/
    │   ├── VerseActionsRow.kt
    │   └── VerseHeaderMolecule.kt
    ├── components/
    │   └── VerseCard.kt
    ├── screens/
    │   └── BibleReadingScreen.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

---

## 👥 Membres du Groupe

- **MONTCHO Odilon**
- **LODOUHOUE Magnifica**
- **AHOTON Lydia**
- **AHOUANSSOU Fani**

---

## 🔀 Répartition des Tâches par Branche

| Branche | Membre(s) / Responsabilité | Description des réalisations |
| :--- | :--- | :--- |
| `feat/atoms-resources` | **MONTCHO Odilon** | Configuration complète de `strings.xml` (5 versets minimum sans texte codé en dur), création du modèle de données `Verse.kt`, source de données `VerseRepository.kt` (`sampleVerses`), et développement des Atoms UI (`VerseReferenceBadge`, `VerseBodyText`, `ActionIconAtom`, `BookTitleText`, `TranslationLabel`). |
| `feat/molecules` | **LODOUHOUE Magnifica** | Implémentation des molécules stateless `VerseHeaderMolecule` et `VerseActionsRow`, intégration de deux variantes de la hiérarchie de boutons Material 3 (`IconButton` et `OutlinedButton`), et gestion dynamique des icônes de favoris. |
| `feat/verse-card` | **AHOTON Lydia** | Assemblage du composant réutilisable `VerseCard` basé sur Material 3 `Card`, structuration atomique (`Column` -> `VerseHeaderMolecule` -> `Spacer` -> `VerseBodyText` -> `Spacer` -> `VerseActionsRow`), et assurance de la lisibilité sans chevauchement. |
| `feat/reading-screen` | **AHOUANSSOU Fani** | Conception de l'écran principal `BibleReadingScreen` (Scaffold, TopAppBar, LazyColumn optimisée avec `key`), et intégration de la logique d'état et des effets de bord dans `MainActivity` (`rememberSaveable`, Share Intent, ClipboardManager, Toasts). |

---

## 📷 Aperçu de l'Application

![Capture d'écran Bible App](docs/screenshot.png)

*(Placez votre capture d'écran dans le dossier `docs/screenshot.png`)*

---

## 🚀 Instructions pour Lancer le Projet

### Prérequis
- **Android Studio** (version Jellyfish ou plus récente recommandée).
- **JDK 11** ou supérieur.
- **Android SDK** API 24 (Android 7.0) minimum.

### Étapes de lancement
1. **Cloner le dépôt Git :**
   ```bash
   git clone <url-du-dépôt>
   cd bible
   ```
2. **Ouvrir le projet dans Android Studio.**
3. **Synchroniser Gradle :** Attendre la fin du Gradle Sync.
4. **Exécuter l'application :**
   - Sélectionner un émulateur ou un appareil physique Android connecté.
   - Cliquer sur le bouton **Run** (`Shift + F10` ou l'icône ▶️).

---

## ✨ Points Forts & Respect des Consignes
- 🎨 **Material 3 & Dark/Light Theme** : Palette de couleurs complète et typographie optimisée.
- ⚛️ **Atomic Design** : Séparation stricte entre Atoms, Molecules, Components et Screens.
- 🔄 **State Hoisting** : Tous les composants UI sont Stateless ; l'état (`bookmarkedIds`) est centralisé dans `MainActivity` et conservé lors des rotations via `rememberSaveable`.
- 🌐 **100% Traduisible / i18n** : Aucun texte en dur, utilisation systématique de `stringResource(...)`.
- 📱 **Accessibilité (a11y)** : `contentDescription` renseigné pour toutes les icônes interactives.
- ⚡ **Previews Fonctionnelles** : `@Preview` intégrée sur chaque Atom, Molécule, Composant et Écran.
