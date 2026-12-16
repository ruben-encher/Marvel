package edu.iesam.marvelapp.features.superheroes.data


import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

/*
* Clase encargada de gestionar la fuente de datos: xml, base de daots, API, etc.
* */

class SuperHeroDataRepository (private val xmlLocalDataSource: SuperHeroXmlLocalDataSource,
    val apiRemoteDataSource: SuperHeroApiRemoteDataSource) : SuperHeroRepository{

    override suspend fun getAll(): Result<List<SuperHero>> {
        return apiRemoteDataSource.getSuperHeroes()
    }


}