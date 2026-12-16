package edu.iesam.marvelapp.features.superheroes.data.remote

import retrofit2.http.GET

interface SuperHeroApiService {

    @GET("all.json")
    suspend fun getSuperHeroes(): List<SuperHeroApiModel>
}