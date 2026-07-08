package com.example.ecran_detail_produit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ecran_detail_produit.ui.theme.EcrandetailproduitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcrandetailproduitTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DeveloperProfileScreen(
                        profile = sampleProfile(),
                        onContactClick = {
                            // Callback vide : pas de vraie action pour ce devoir
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// ======================================================================
// Données locales (profil fictif full-stack)
// ======================================================================

data class Project(
    val id: Int,
    val name: String,
    val description: String,
    val stack: String
)

data class DeveloperProfile(
    val name: String,
    val role: String,
    val description: String,
    val email: String,
    val location: String,
    val availability: String,
    val technologies: List<String>,
    val projects: List<Project>
)

fun sampleProfile(): DeveloperProfile {
    return DeveloperProfile(
        name = "Charles Cartier",
        role = "Développeur Full-Stack",
        description = "Développeur full-stack passionné, à l'aise aussi bien côté front que back. " +
            "J'aime concevoir des interfaces soignées et des API robustes, avec une attention " +
            "particulière à la lisibilité du code et à l'expérience utilisateur.",
        email = "charles.cartier@example.com",
        location = "Paris, France",
        availability = "Disponible pour un poste",
        technologies = listOf(
            "Kotlin",
            "Jetpack Compose",
            "JavaScript",
            "TypeScript",
            "React",
            "Node.js",
            "Python",
            "PostgreSQL",
            "Docker",
            "Git"
        ),
        projects = listOf(
            Project(
                id = 1,
                name = "Product Explorer",
                description = "Application Android de catalogue produit construite avec Jetpack Compose.",
                stack = "Kotlin • Compose • Material 3"
            ),
            Project(
                id = 2,
                name = "TaskFlow API",
                description = "API REST de gestion de tâches avec authentification et base relationnelle.",
                stack = "Node.js • Express • PostgreSQL"
            ),
            Project(
                id = 3,
                name = "Portfolio Web",
                description = "Site portfolio responsive avec animations et mode sombre.",
                stack = "React • TypeScript • Tailwind"
            ),
            Project(
                id = 4,
                name = "DevChat",
                description = "Application de messagerie temps réel pour équipes de développement.",
                stack = "React • Socket.io • Docker"
            )
        )
    )
}

// ======================================================================
// Composables réutilisables
// ======================================================================

// Avatar dans un Box : image placeholder + badge « disponible » superposé
@Composable
fun ProfileAvatar(
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Image(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Avatar du développeur",
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
        )
        Surface(
            modifier = Modifier.align(Alignment.BottomEnd),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Développeur disponible",
                modifier = Modifier
                    .padding(4.dp)
                    .size(20.dp)
            )
        }
    }
}

// En-tête : nom + rôle
@Composable
fun ProfileHeader(
    name: String,
    role: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = role,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

// Petit intitulé de section
@Composable
fun SectionTitle(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )
}

// Pastille de technologie (Surface)
@Composable
fun TechnologyChip(
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.secondary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            style = MaterialTheme.typography.labelLarge
        )
    }
}

// Liste horizontale des compétences (LazyRow)
@Composable
fun SkillsRow(
    technologies: List<String>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(technologies) { techno ->
            TechnologyChip(label = techno)
        }
    }
}

// Carte de description
@Composable
fun DescriptionCard(
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(16.dp)
        )
    }
}

// Carte d'un projet réutilisable
@Composable
fun ProjectCard(
    project: Project,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = project.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = project.stack,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = project.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

// Zone de contact : email en TextField lecture seule + infos avec icônes
@Composable
fun ContactCard(
    email: String,
    location: String,
    availability: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = {},
                readOnly = true,
                label = { Text(text = "Email") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = null
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = "Localisation",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = location,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Disponibilité",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = availability,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

// Bouton d'action principal
@Composable
fun ContactButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = Icons.Default.Email,
            contentDescription = null
        )
        Text(
            text = "Contacter",
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

// ======================================================================
// Écran principal (LazyColumn qui assemble les sections)
// ======================================================================

@Composable
fun DeveloperProfileScreen(
    profile: DeveloperProfile,
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ProfileAvatar()
        }
        item {
            ProfileHeader(
                name = profile.name,
                role = profile.role
            )
        }
        item {
            DescriptionCard(description = profile.description)
        }
        item {
            SectionTitle(text = "Compétences")
        }
        item {
            SkillsRow(technologies = profile.technologies)
        }
        item {
            SectionTitle(text = "Contact")
        }
        item {
            ContactCard(
                email = profile.email,
                location = profile.location,
                availability = profile.availability
            )
        }
        item {
            SectionTitle(text = "Projets")
        }
        items(
            items = profile.projects,
            key = { project -> project.id }
        ) { project ->
            ProjectCard(project = project)
        }
        item {
            ContactButton(
                onClick = onContactClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// ======================================================================
// Previews (rendu clair + rendu sombre)
// ======================================================================

@Preview(
    showBackground = true,
    name = "Profil - Light Theme",
    heightDp = 1500
)
@Composable
fun DeveloperProfileLightPreview() {
    EcrandetailproduitTheme(darkTheme = false) {
        DeveloperProfileScreen(
            profile = sampleProfile(),
            onContactClick = {}
        )
    }
}

@Preview(
    showBackground = true,
    name = "Profil - Dark Theme",
    heightDp = 1500
)
@Composable
fun DeveloperProfileDarkPreview() {
    EcrandetailproduitTheme(darkTheme = true) {
        DeveloperProfileScreen(
            profile = sampleProfile(),
            onContactClick = {}
        )
    }
}
