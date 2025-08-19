package com.gorrotowi.poket.data.datasource.network.pokemondetail

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonDetailService {
    @GET("pokemon/{tag}")
    suspend fun getPokemonDetailBy(@Path("tag") tag: String): Response<PokemonDetail>
}