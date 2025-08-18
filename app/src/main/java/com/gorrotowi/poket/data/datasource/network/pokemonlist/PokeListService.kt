package com.gorrotowi.poket.data.datasource.network.pokemonlist

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PokeListService {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): Response<PokeList>

}