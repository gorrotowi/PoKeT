package com.gorrotowi.poket.data.repository

import com.gorrotowi.poket.data.datasource.network.pokemondetail.PokemonDetail
import com.gorrotowi.poket.data.datasource.network.pokemondetail.PokemonDetailService
import com.gorrotowi.poket.data.datasource.network.pokemonlist.PokeListService
import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.domain.model.PokemonDetailEntity
import com.gorrotowi.poket.domain.model.PokemonStat
import com.gorrotowi.poket.domain.model.toPokeItemList
import com.gorrotowi.poket.domain.repository.PokemonRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class PokemonRepositoryImpl(
    private val pokemonService: PokeListService,
    private val pokemonDetailService: PokemonDetailService,
) : PokemonRepository {


    override fun getPokemonList(
        limit: Int,
        offset: Int
    ): Flow<Result<List<PokeItem>>> {
        return flow {
            emit(Result.Loading)
            delay(500)
            val response = pokemonService.getPokemonList(limit, offset)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                emit(Result.Success(body.toPokeItemList()))
            } else {
                emit(Result.Error(Throwable(response.message())))
            }
        }
    }

    override fun getPokemonDetail(tag: String): Flow<Result<PokemonDetailEntity>> {
        return flow {
            emit(Result.Loading)
            val response = pokemonDetailService.getPokemonDetailBy(tag)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                emit(Result.Success(body.toPokemonDetailEntity()))
            } else {
                emit(Result.Error(Throwable(response.message())))
            }
        }
    }

    fun PokemonDetail.toPokemonDetailEntity(): PokemonDetailEntity {
        val types = this.types?.mapNotNull { type -> type?.type?.name } ?: emptyList()
        val stats = this.stats?.mapNotNull { stat ->
            PokemonStat(name = stat?.stat?.name ?: "", value = stat?.baseStat ?: 0)
        } ?: emptyList()
        val urlImage = sprites?.other?.showdown?.frontDefault ?: ""
        return PokemonDetailEntity(
            id = this.id ?: 0,
            name = this.name ?: "",
            height = this.height ?: 0,
            weight = this.weight ?: 0,
            types = types,
            stats = stats,
            urlImage = urlImage,
        )
    }
}