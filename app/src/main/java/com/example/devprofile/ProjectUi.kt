package com.example.devprofile

data class ProjectUi(
    val id: Int,
    val title: String,
    val description: String,
    val technologies: List<String>
)

fun sampleProjects(): List<ProjectUi> {
    return listOf(
        ProjectUi(
            id = 1,
            title = "KeskonMange",
            description = "Application web de recherche de recettes de cuisine.",
            technologies = listOf("React", "Node.js", "PostgreSQL")
        ),
        ProjectUi(
            id = 2,
            title = "DevProfile",
            description = "Application Android présentant un profil développeur.",
            technologies = listOf("Kotlin", "Jetpack Compose")
        ),
        ProjectUi(
            id = 3,
            title = "Blockchain PoA",
            description = "Création d'une blockchain avec un consensus Proof of Authority.",
            technologies = listOf("Python", "Blockchain")
        )
    )
}