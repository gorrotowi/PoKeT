package com.gorrotowi.poket.domain.model

data class PokeItem(
    val pokeIndex: Int,
    val name: String,
    val urlSprite: String,
    val types: List<String>,
)