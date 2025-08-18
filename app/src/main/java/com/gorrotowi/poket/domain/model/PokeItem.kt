package com.gorrotowi.poket.domain.model

import com.gorrotowi.poket.data.datasource.network.pokemonlist.PokeList

data class PokeItem(
    val pokeIndex: Int,
    val name: String,
    val urlSprite: String,
    val types: List<String>,
)

fun PokeList.toPokeItemList(): List<PokeItem> {
    val pokeItemList = mutableListOf<PokeItem>()
    results?.mapNotNull { resultsItem ->
        PokeItem(
            pokeIndex = resultsItem?.url?.split("/".toRegex())?.dropLast(1)?.last()?.toInt() ?: 0,
            name = resultsItem?.name ?: "",
            urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png",
            types = listOf("fire", "water")
        )
    }
    return pokeItemList
}