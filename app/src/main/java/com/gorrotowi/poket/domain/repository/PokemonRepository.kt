package com.gorrotowi.poket.domain.repository

import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokeItem
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    fun getPokemonList(limit: Int, offset: Int): Flow<Result<List<PokeItem>>>
}