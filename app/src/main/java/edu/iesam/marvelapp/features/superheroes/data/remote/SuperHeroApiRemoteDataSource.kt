package edu.iesam.marvelapp.features.superheroes.data.remote

import edu.iesam.marvelapp.core.remote.api.ApiClient
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroApiRemoteDataSource(
    private val superHeroApiService: SuperHeroApiService = ApiClient.create(SuperHeroApiService::class.java)
) {

    suspend fun getSuperHeroes(): Result<List<SuperHero>> {
        //Opción Lambda
        return ApiClient.safeApiCall {
            superHeroApiService.getSuperHeroes().map {
                it.toDomain()
            }
        }
    }

}