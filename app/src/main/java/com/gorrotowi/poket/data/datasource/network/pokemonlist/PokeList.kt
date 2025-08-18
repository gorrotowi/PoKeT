package com.gorrotowi.poket.data.datasource.network.pokemonlist

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokeList(

    @param:Json(name = "next")
    val next: String? = null,

    @param:Json(name = "previous")
    val previous: String? = null,

    @param:Json(name = "count")
    val count: Int? = null,

    @param:Json(name = "results")
    val results: List<ResultsItem?>? = null
)

@JsonClass(generateAdapter = true)
data class ResultsItem(

    @param:Json(name = "name")
    val name: String? = null,

    @param:Json(name = "url")
    val url: String? = null
)
