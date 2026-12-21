package edu.iesam.marvelapp.features.superheroes.domain

class GetSuperHeroesUseCase(private val superHeroRepository: SuperHeroRepository) {

    suspend operator fun invoke() : Result<List<SuperHero>> {
        return superHeroRepository.getAll()
    }
}