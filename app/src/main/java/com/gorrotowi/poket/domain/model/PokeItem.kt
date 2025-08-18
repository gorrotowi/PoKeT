package com.gorrotowi.poket.domain.model

import com.gorrotowi.poket.data.datasource.network.pokemonlist.PokeList

data class PokeItem(
    val pokeIndex: Int,
    val name: String,
    val urlSprite: String,
    val types: List<String>,
)

fun PokeList.toPokeItemList(): List<PokeItem> {
    return results?.mapNotNull { resultsItem ->
        val pokeIndex = resultsItem?.url?.split("/".toRegex())?.dropLast(1)?.last()?.toInt() ?: 0
        PokeItem(
            pokeIndex = pokeIndex,
            name = resultsItem?.name ?: "",
            urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$pokeIndex.png",
            types = listOf("fire", "water")
        )
    } ?: emptyList()
}

val pokemonTestList = mutableListOf(
    PokeItem(
        pokeIndex = 1,
        name = "bulbasaur",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png",
        types = listOf("grass", "poison")
    ),
    PokeItem(
        pokeIndex = 2,
        name = "ivysaur",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/2.png",
        types = listOf("grass", "poison")
    ),
    PokeItem(
        pokeIndex = 3,
        name = "venusaur",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/3.png",
        types = listOf("grass", "poison")
    ),
    PokeItem(
        pokeIndex = 4,
        name = "charmander",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/4.png",
        types = listOf("fire")
    ),
    PokeItem(
        pokeIndex = 5,
        name = "charmeleon",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/5.png",
        types = listOf("fire")
    ),
    PokeItem(
        pokeIndex = 6,
        name = "charizard",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/6.png",
        types = listOf("fire", "flying")
    ),
    PokeItem(
        pokeIndex = 7,
        name = "squirtle",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/7.png",
        types = listOf("water")
    ),
    PokeItem(
        pokeIndex = 8,
        name = "wartortle",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/8.png",
        types = listOf("water")
    ),
    PokeItem(
        pokeIndex = 9,
        name = "blastoise",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/9.png",
        types = listOf("water")
    ),
    PokeItem(
        pokeIndex = 10,
        name = "caterpie",
        urlSprite = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/10.png",
        types = listOf("bug")
    )
)