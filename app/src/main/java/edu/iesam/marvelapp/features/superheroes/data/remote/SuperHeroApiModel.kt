package edu.iesam.marvelapp.features.superheroes.data.remote

import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

data class SuperHeroApiModel(
    val id: String,
    val name: String,
    val slug: String,
    val images: SuperHeroImages,
    val work: WorkOccupation
)

data class SuperHeroImages(val sm: String, val md: String)
data class WorkOccupation(val occupation: String)

fun SuperHeroApiModel.toDomain(): SuperHero {
    return SuperHero(
        this.id,
        this.name,
        this.slug,
        this.images.md,
        this.work.occupation
    )
}