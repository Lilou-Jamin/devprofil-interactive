
package com.example.devprofile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devprofile.ui.theme.DevProfileTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.PaddingValues
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DevProfileTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProfileContainer(
                        nom = "Lilou Jamin",
                        role = "Étudiante en master d'informatique",
                        description = "Passionnée par le développement web, je souhaite devenir développeuse fullstack",
                        competences = listOf("VueJS", "Node", "Python", "Kotlin", "Git / GitHub", "Docker"),
                        disponibilite = "Disponible pour une alternance",
                    )
                }
            }
        }
    }
}

@Composable
fun EcranProfil(
    nom: String,
    role: String,
    description: String,
    competences: List<String>,
    projets: List<ProjectUi>,
    disponibilite: String,
    searchQuery: String,
    showOnlyFavorites: Boolean,
    favoriteProjectIds: List<Int>,
    onSearchQueryChange: (String) -> Unit,
    onToggleFavoriteFilter: () -> Unit,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    FicheProfil(
        nom = nom,
        role = role,
        description = description,
        competences = competences,
        projets = projets,
        disponibilite = disponibilite,
        searchQuery = searchQuery,
        showOnlyFavorites = showOnlyFavorites,
        favoriteProjectIds = favoriteProjectIds,
        onSearchQueryChange = onSearchQueryChange,
        onToggleFavoriteFilter = onToggleFavoriteFilter,
        onFavoriteClick = onFavoriteClick,
        modifier = modifier
    )
}

@Composable
fun EnteteProfil(
    nom: String,
    role: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(100.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_avatar),
                    contentDescription = "Avatar du développeur",
                    modifier = Modifier
                        .size(100.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        )
                        .padding(20.dp),
                    colorFilter = ColorFilter.tint(
                        MaterialTheme.colorScheme.onPrimary
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = nom,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = role,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun DescriptionProfil(
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "À propos",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun CompetenceProfil(
    competence: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Text(
            text = competence,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun ListeCompetences(
    competences: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = "Mes compétences",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(competences) { competence ->
                CompetenceProfil(competence = competence)
            }
        }
    }
}

@Composable
fun ProjetProfil(
    project: ProjectUi,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )

                IconButton(onClick = onFavoriteClick) {
                    Icon(
                        imageVector = if (isFavorite) {
                            Icons.Default.Favorite
                        } else {
                            Icons.Default.FavoriteBorder
                        },
                        contentDescription = if (isFavorite) {
                            "Retirer des favoris"
                        } else {
                            "Ajouter aux favoris"
                        },
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = project.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = project.technologies.joinToString(" • "),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
@Composable
fun ListeProjets(
    projets: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Mes projets",
            style = MaterialTheme.typography.titleLarge
        )

        sampleProjects().forEach { projet ->
            ProjetProfil(
                project = projet,
                isFavorite = false,
                onFavoriteClick = {}
            )
        }
    }
}

@Composable
fun DisponibiliteProfil(
    disponibilite: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = disponibilite,
        onValueChange = {},
        readOnly = true,
        label = {
            Text("Disponibilité")
        },
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun ActionProfil(
    texte: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_email),
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(text = texte)
    }
}


@Composable
fun FicheProfil(
    nom: String,
    role: String,
    description: String,
    competences: List<String>,
    projets: List<ProjectUi>,
    disponibilite: String,
    searchQuery: String,
    showOnlyFavorites: Boolean,
    favoriteProjectIds: List<Int>,
    onSearchQueryChange: (String) -> Unit,
    onToggleFavoriteFilter: () -> Unit,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        item {
            EnteteProfil(nom = nom, role = role)
        }

        item {
            DescriptionProfil(description = description)
        }

        item {
            ListeCompetences(competences = competences)
        }

        item {
            Text(
                text = "Mes projets",
                style = MaterialTheme.typography.titleLarge
            )
        }

        item {
            FiltresProjets(
                searchQuery = searchQuery,
                showOnlyFavorites = showOnlyFavorites,
                projectCount = projets.size,
                onSearchQueryChange = onSearchQueryChange,
                onToggleFavoriteFilter = onToggleFavoriteFilter
            )
        }

        if (projets.isEmpty()) {
            item {
                AucunProjet()
            }
        }

        items(
            items = projets,
            key = { project -> project.id }
        ) { project ->
            ProjetProfil(
                project = project,
                isFavorite = favoriteProjectIds.contains(project.id),
                onFavoriteClick = {
                    onFavoriteClick(project.id)
                }
            )
        }

        item {
            Text(
                text = "Contact",
                style = MaterialTheme.typography.titleLarge
            )
        }
        item {
            ContactProfil(
                disponibilite = disponibilite
            )
        }
    }
}

@Preview(
    name = "Profil - Mode clair",
    showBackground = true,
    widthDp = 400,
    heightDp = 1000
)
@Composable
fun PreviewProfilClair() {
    DevProfileTheme(darkTheme = false) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            EcranProfil(
                nom = "Lilou Jamin",
                role = "Étudiante en master d'informatique",
                description = "Passionnée par le développement web, je souhaite devenir développeuse fullstack",
                competences = listOf("VueJS", "Node", "Python", "Kotlin", "Git / GitHub", "Docker"),
                projets = sampleProjects(),
                disponibilite = "Disponible pour une alternance",
                searchQuery = "",
                showOnlyFavorites = false,
                favoriteProjectIds = emptyList(),
                onSearchQueryChange = {},
                onToggleFavoriteFilter = {},
                onFavoriteClick = {},
            )
        }
    }
}

@Preview(
    name = "Profil - Mode sombre",
    showBackground = true,
    widthDp = 400,
    heightDp = 1000
)
@Composable
fun PreviewProfilSombre() {
    DevProfileTheme(darkTheme = true) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            EcranProfil(
                nom = "Lilou Jamin",
                role = "Étudiante en master d'informatique",
                description = "Passionnée par le développement web, je souhaite devenir développeuse fullstack",
                competences = listOf("VueJS", "Node", "Python", "Kotlin", "Git / GitHub", "Docker"),
                projets = sampleProjects(),
                disponibilite = "Disponible pour une alternance",
                searchQuery = "",
                showOnlyFavorites = false,
                favoriteProjectIds = emptyList(),
                onSearchQueryChange = {},
                onToggleFavoriteFilter = {},
                onFavoriteClick = {},
            )
        }
    }
}

@Composable
fun FiltresProjets(
    searchQuery: String,
    showOnlyFavorites: Boolean,
    projectCount: Int,
    onSearchQueryChange: (String) -> Unit,
    onToggleFavoriteFilter: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Rechercher un projet")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )
            },
            singleLine = true
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = !showOnlyFavorites,
                onClick = {
                    if (showOnlyFavorites) {
                        onToggleFavoriteFilter()
                    }
                },
                label = {
                    Text("Tous")
                }
            )

            FilterChip(
                selected = showOnlyFavorites,
                onClick = {
                    if (!showOnlyFavorites) {
                        onToggleFavoriteFilter()
                    }
                },
                label = {
                    Text("Favoris")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null
                    )
                }
            )
        }

        Text(
            text = "$projectCount projet(s) affiché(s)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun AucunProjet(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Aucun projet correspondant",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ProfileContainer(
    nom: String,
    role: String,
    description: String,
    competences: List<String>,
    disponibilite: String,
    modifier: Modifier = Modifier,
    profileViewModel: ProfileViewModel = viewModel()
) {
    val uiState by profileViewModel.uiState.collectAsState()

    EcranProfil(
        nom = nom,
        role = role,
        description = description,
        competences = competences,
        projets = uiState.projects,
        disponibilite = disponibilite,
        searchQuery = uiState.searchQuery,
        showOnlyFavorites = uiState.showOnlyFavorites,
        favoriteProjectIds = uiState.favoriteProjectIds,
        onSearchQueryChange = profileViewModel::onSearchQueryChange,
        onToggleFavoriteFilter = profileViewModel::onToggleFavoriteFilter,
        onFavoriteClick = profileViewModel::onFavoriteClick,
        modifier = modifier
    )
}

@Composable
fun ContactProfil(
    disponibilite: String,
    modifier: Modifier = Modifier
) {
    var showContact by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        DisponibiliteProfil(
            disponibilite = disponibilite
        )

        ActionProfil(
            texte = if (showContact) {
                "Masquer mes coordonnées"
            } else {
                "Me contacter"
            },
            onClick = {
                showContact = !showContact
            }
        )

        if (showContact) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Mes coordonnées",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Email : ljamin@example.com",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "GitHub : github.com/Lilou-Jamin",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Preview(
    name = "Profil",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun EcranProfilInitialPreview() {
    DevProfileTheme {
        EcranProfil(
            nom = "Lilou Jamin",
            role = "Étudiante en master d'informatique",
            description = "Passionnée par le développement web, je souhaite devenir développeuse fullstack",
            competences = listOf("VueJS", "Node", "Python", "Kotlin", "Git / GitHub", "Docker"),
            projets = sampleProjects(),
            disponibilite = "Disponible pour une alternance",
            searchQuery = "",
            showOnlyFavorites = false,
            favoriteProjectIds = emptyList(),
            onSearchQueryChange = {},
            onToggleFavoriteFilter = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(
    name = "Profil",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun EcranProfilFavoritesPreview() {
    DevProfileTheme {

        val favoriteIds = listOf(1, 2)

        EcranProfil(
            nom = "Lilou Jamin",
            role = "Étudiante en master d'informatique",
            description = "Passionnée par le développement web, je souhaite devenir développeuse fullstack",
            competences = listOf("VueJS", "Node", "Python", "Kotlin", "Git / GitHub", "Docker"),
            projets = sampleProjects().filter {
                it.id == 2
            },
            disponibilite = "Disponible pour une alternance",
            searchQuery = "Kotlin",
            showOnlyFavorites = true,
            favoriteProjectIds = favoriteIds,
            onSearchQueryChange = {},
            onToggleFavoriteFilter = {},
            onFavoriteClick = {}
        )
    }
}