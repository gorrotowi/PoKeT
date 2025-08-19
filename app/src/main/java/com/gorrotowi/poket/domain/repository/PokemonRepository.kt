package com.gorrotowi.poket.domain.repository

import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.domain.model.PokemonDetailEntity
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    fun getPokemonList(limit: Int, offset: Int): Flow<Result<List<PokeItem>>>
    fun getPokemonDetail(tag: String): Flow<Result<PokemonDetailEntity>>
}