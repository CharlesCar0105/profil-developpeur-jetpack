# Profil Développeur

Application Android construite avec **Jetpack Compose** dans le cadre du devoir
« Amélioration UI ». Elle affiche la fiche de profil d'un développeur full-stack
(fictif) à partir de **données locales**, sans aucune source de données distante.

## Description

L'application présente, sur un seul écran défilant, le profil d'un développeur :
avatar avec badge de disponibilité, nom et rôle, description, liste de compétences,
zone de contact et liste de projets, avec un bouton d'action « Contacter ».
L'interface s'adapte automatiquement au **thème clair** et au **thème sombre**.

Toutes les données sont écrites directement en Kotlin (`sampleProfile()`) : pas d'API,
pas de base de données, pas de gestion d'état avancée.

## Composants Compose utilisés

- **Text** — nom, rôle, description, intitulés de section, informations
- **Button** — action principale « Contacter »
- **Icon** — étoile (projets), email, localisation, disponibilité, badge avatar
- **Image** — avatar placeholder (icône de l'application, rognée en cercle)
- **Card** — description, chaque projet, zone de contact
- **OutlinedTextField** (lecture seule) — affichage structuré de l'email
- **Surface** — pastilles de compétences et badge de disponibilité

## Layouts utilisés

- **Column** — structure verticale des en-têtes et du contenu des cartes
- **Row** — alignement icône + texte (stack projet, localisation, disponibilité)
- **Box** — superposition du badge de disponibilité sur l'avatar
- **Spacer** — espacements internes entre les éléments des cartes
- **Surface** — zones visuelles cohérentes avec le thème (chips, badge)
- **LazyColumn** — écran principal (défilement vertical + liste des projets)
- **LazyRow** — liste horizontale des compétences

## Liste affichée avec LazyColumn / LazyRow

L'écran repose sur une **`LazyColumn`** qui assemble toutes les sections et affiche
la **liste des projets** via `items(profile.projects, key = { it.id })`, chaque projet
étant rendu par le composable réutilisable **`ProjectCard`**.

À l'intérieur, la section « Compétences » utilise une **`LazyRow`** qui parcourt
`profile.technologies` et affiche chaque technologie avec le composable réutilisable
**`TechnologyChip`**. Les listes sont *lazy* : seuls les éléments visibles sont composés,
et la clé stable (`id`) garantit une identité correcte de chaque élément.

## Choix de thème (Material Design 3)

Le thème `EcrandetailproduitTheme` centralise l'identité visuelle :

- **colorScheme** — une palette **claire** et une palette **sombre** définies avec des
  rôles Material (`primary`, `secondary`, `background`, `surface`, `onSurface`…).
  La bonne palette est choisie automatiquement selon `isSystemInDarkTheme()`.
- **typography** — `ProductTypography`, une échelle typographique personnalisée
  (titres en gras/semi-gras, corps de texte lisible).
- **shapes** — `ProductShapes`, des arrondis cohérents (`small` → `extraLarge`)
  réutilisés par les cartes et les pastilles.

Aucune couleur n'est écrite « en dur » dans les composants : ils lisent tout depuis
`MaterialTheme`, ce qui garantit une interface cohérente en clair comme en sombre.

## Captures d'écran

| Thème clair | Thème sombre |
|-------------|--------------|
| ![Profil - thème clair](screenshots/profil-light.png) | ![Profil - thème sombre](screenshots/profil-dark.png) |

Deux previews sont également disponibles dans `MainActivity.kt` :
`DeveloperProfileLightPreview` et `DeveloperProfileDarkPreview`.

## Notions du chapitre Compose UI réutilisées

Ce projet réutilise l'ensemble des notions vues dans le chapitre Compose UI :

- les **composants fondamentaux** (Text, Button, Icon, Image, Card, TextField) ;
- les **layouts** (Column, Row, Box, Spacer, Surface) ;
- les **listes modernes** (LazyColumn et LazyRow avec `item` / `items`) ;
- des **composables réutilisables** avec paramètres, `modifier: Modifier = Modifier`
  et callbacks (`ProfileAvatar`, `TechnologyChip`, `ProjectCard`, `ContactCard`…) ;
- **Material Design 3** (colorScheme, typography, shapes) et l'adaptation
  **thème clair / sombre** vérifiée par deux previews.
