package com.gorrotowi.poket.di

import com.gorrotowi.poket.data.datasource.network.pokemondetail.PokemonDetailService
import com.gorrotowi.poket.data.datasource.network.pokemonlist.PokeListService
import com.gorrotowi.poket.data.repository.PokemonRepositoryImpl
import com.gorrotowi.poket.domain.repository.PokemonRepository
import org.koin.dsl.module


fun providesPokemonRepository(pokeListService: PokeListService, pokemonDetailService: PokemonDetailService): PokemonRepository {
    return PokemonRepositoryImpl(pokeListService, pokemonDetailService)
}

val repositoryModule = module {
    factory { providesPokemonRepository(get(), get()) }
}