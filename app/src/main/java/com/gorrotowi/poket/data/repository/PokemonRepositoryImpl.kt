package com.gorrotowi.poket.data.repository

import com.gorrotowi.poket.data.datasource.network.pokemonlist.PokeListService
import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.domain.model.toPokeItemList
import com.gorrotowi.poket.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class PokemonRepositoryImpl(
    private val pokemonService: PokeListService
) : PokemonRepository {


    override fun getPokemonList(
        limit: Int,
        offset: Int
    ): Flow<Result<List<PokeItem>>> {
        return flow {
            emit(Result.Loading)
            val response = pokemonService.getPokemonList(limit, offset)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                emit(Result.Success(body.toPokeItemList()))
            } else {
                emit(Result.Error(Throwable(response.message())))
            }
        }
    }
}