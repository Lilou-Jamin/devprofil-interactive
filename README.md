# Profil développeur interactif 

## 1. Description du projet

Ce projet a été réalisé dans le cadre du cours de développement Android avec Jetpack Compose. Il reprend mon application Profil développeur réalisée lors du précédent devoir, en y ajoutant des fonctionnalités interactives pour en faire un petit portfolio.

L'interface utilise toujours Material Design 3 et les données restent locales à l'application.

## 2. États gérés par l'application

Les principaux états de l'application sont regroupés dans la data class `ProfileUiState`.

| État | Description |
| --- | --- |
| `searchQuery` | Texte renseigné dans la barre de recherche |
| `showOnlyFavorites` | Indique si le filtre des favoris est activé |
| `favoriteProjectIds` | Liste des identifiants des projets mis en favoris |
| `projects` | Liste des projets actuellement affichés |

Le nombre de projets affichés est directement calculé à partir de la taille de la liste `projects`. Il n'est donc pas nécessaire de créer un état supplémentaire pour le compteur.

## 3. Gestion de l'état local

J'ai choisi de conserver l'affichage des informations de contact directement dans le composable `ContactProfil`.

Cet état est représenté par une variable booléenne :

```kotlin
var showContact by rememberSaveable {
    mutableStateOf(false)
}
```

Lorsque l'utilisateur clique sur le bouton "Me contacter", la valeur de cette variable est inversée, ce qui permet d'afficher ou de masquer les coordonnées.
J'ai utilisé `rememberSaveable` plutôt que `remember` pour que cet état puisse être conservé lors d'une rotation de l'écran.

## 4. State Hoisting

Le composable `EcranProfil` est stateless car il ne gère pas directement l'état principal de l'application. Il reçoit les différentes valeurs dont il a besoin sous forme de paramètres ainsi que des callbacks pour transmettre les actions de l'utilisateur. Cela permet de séparer la partie affichage de la logique de gestion des états et de rendre les composables plus facilement réutilisables.

## 5. Rôle du ViewModel

Le `ProfileViewModel` est responsable de la gestion de l'état principal de mon application.

Il permet notamment de :
- Stocker la liste complète des projets.
- Modifier le texte de recherche.
- Activer ou désactiver le filtre des favoris.
- Ajouter ou retirer un projet des favoris.
- Recalculer la liste des projets à afficher.

La fonction `filterProjects()` permet de combiner la recherche avec le filtre des favoris. Le ViewModel permet aussi de conserver l'état principal de l'application lors d'une rotation de l'écran.

## 6. Utilisation de StateFlow

Dans mon ViewModel, j'utilise un `MutableStateFlow` privé pour stocker l'état de l'application.

Une version publique de type `StateFlow` est ensuite exposée pour que l'interface puisse observer cet état sans pouvoir le modifier directement.

Le composable `ProfileContainer` récupère cet état grâce à :

```kotlin
val uiState by profileViewModel.uiState.collectAsState()
```

Lorsqu'un utilisateur effectue une action, le ViewModel met à jour son état en utilisant les fonctions `update()` et `copy()`. Compose est alors informé du changement et recompose les parties de l'interface concernées. Par exemple, lorsqu'un utilisateur écrit dans la barre de recherche, le ViewModel filtre les projets puis publie un nouvel état. La liste des projets et le compteur sont alors automatiquement mis à jour.

## 7. Organisation du code

| Élément | Rôle |
| --- | --- |
| `MainActivity` | Point d'entrée de l'application |
| `ProjectUi` | Data class représentant un projet |
| `sampleProjects()` | Contient les données locales des projets |
| `ProfileUiState` | Regroupe les différents états de l'écran |
| `ProfileViewModel` | Gère les états et les actions de l'utilisateur |
| `ProfileContainer` | Fait le lien entre le ViewModel et l'interface Compose |
| `EcranProfil` | Composable stateless représentant l'écran principal |
| `FicheProfil` | Organise les différents composants du profil dans une LazyColumn |
| `EnteteProfil` | Affiche le nom, le rôle et l'avatar du développeur |
| `DescriptionProfil` | Affiche la présentation du développeur |
| `ListeCompetences` | Affiche les compétences dans une LazyRow |
| `ProjetProfil` | Affiche un projet ainsi que son état favori |
| `FiltresProjets` | Affiche la recherche, les filtres et le compteur |
| `AucunProjet` | Affiche un message lorsque la liste des projets est vide |
| `ContactProfil` | Gère l'affichage des informations de contact |

Les actions de l'utilisateur remontent ensuite jusqu'au ViewModel grâce aux callbacks.

## 8. Previews

Plusieurs previews sont présentes dans le projet pour pouvoir visualiser différents états de l'application directement depuis Android Studio.

- `PreviewProfilClair` : affichage du profil en mode clair.
- `PreviewProfilSombre` : affichage du profil en mode sombre.
- `EcranProfilInitialPreview` : recherche vide, tous les projets affichés et aucun favori.
- `EcranProfilFavoritesPreview` : recherche active sur Kotlin, filtre favoris activé et plusieurs projets enregistrés en favoris.

Ces previews utilisent directement le composable `EcranProfil` sans passer par le ViewModel.

Cela permet de vérifier le rendu de l'interface avec différentes valeurs sans avoir besoin de lancer l'application.

## 9. Résultats application finale
![Application](previews.png)
J'ai notamment pu comprendre la différence entre un état local à un composable et un état principal géré par un ViewModel, ainsi que l'intérêt de séparer la logique de l'application de son interface graphique.
