package com.gorrotowi.poket.domain.model

data class PokemonDetailEntity(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<String>,
    val stats: List<PokemonStat>,
    val urlImage: String
)

data class PokemonStat(val name: String, val value: Int)
