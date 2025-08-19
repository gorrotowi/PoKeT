package com.gorrotowi.poket.data.datasource.network.pokemondetail

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonDetail(

    @param:Json(name = "types")
    val types: List<TypesItem?>? = null,

    @param:Json(name = "species")
    val species: Species? = null,

    @param:Json(name = "stats")
    val stats: List<StatsItem?>? = null,

    @param:Json(name = "base_experience")
    val baseExperience: Int? = null,

    @param:Json(name = "name")
    val name: String? = null,

    @param:Json(name = "weight")
    val weight: Int? = null,

    @param:Json(name = "id")
    val id: Int? = null,

    @param:Json(name = "is_default")
    val isDefault: Boolean? = null,

    @param:Json(name = "sprites")
    val sprites: Sprites? = null,

    @param:Json(name = "forms")
    val forms: List<FormsItem?>? = null,

    @param:Json(name = "height")
    val height: Int? = null,

    @param:Json(name = "order")
    val order: Int? = null
)

@JsonClass(generateAdapter = true)
data class Other(

    @param:Json(name = "showdown")
    val showdown: Showdown? = null
)

@JsonClass(generateAdapter = true)
data class Species(

    @param:Json(name = "name")
    val name: String? = null,

    @param:Json(name = "url")
    val url: String? = null
)

@JsonClass(generateAdapter = true)
data class Sprites(

    @param:Json(name = "other")
    val other: Other? = null,

    @param:Json(name = "front_default")
    val frontDefault: String? = null
)

@JsonClass(generateAdapter = true)
data class FormsItem(

    @param:Json(name = "name")
    val name: String? = null,

    @param:Json(name = "url")
    val url: String? = null
)

@JsonClass(generateAdapter = true)
data class TypesItem(

    @param:Json(name = "slot")
    val slot: Int? = null,

    @param:Json(name = "type")
    val type: Type? = null
)

@JsonClass(generateAdapter = true)
data class StatsItem(

    @param:Json(name = "stat")
    val stat: Stat? = null,

    @param:Json(name = "base_stat")
    val baseStat: Int? = null,

    @param:Json(name = "effort")
    val effort: Int? = null
)

@JsonClass(generateAdapter = true)
data class Type(

    @param:Json(name = "name")
    val name: String? = null,

    @param:Json(name = "url")
    val url: String? = null
)

@JsonClass(generateAdapter = true)
data class Showdown(

    @param:Json(name = "front_default")
    val frontDefault: String? = null
)

@JsonClass(generateAdapter = true)
data class Stat(

    @param:Json(name = "name")
    val name: String? = null,

    @param:Json(name = "url")
    val url: String? = null
)
