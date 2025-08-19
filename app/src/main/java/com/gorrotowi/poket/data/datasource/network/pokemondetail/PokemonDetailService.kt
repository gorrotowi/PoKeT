package com.gorrotowi.poket.data.datasource.network.pokemondetail

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonDetailService {

    @GET("pokemon/{id}")
    suspend fun getPokemonDetailById(@Path("id") id: Int): Response<PokemonDetail>

    @GET("pokemon/{name}")
    suspend fun getPokemonDetailByName(@Path("name") name: String): Response<PokemonDetail>
}