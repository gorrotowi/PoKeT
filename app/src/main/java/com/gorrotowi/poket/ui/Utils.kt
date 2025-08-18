package com.gorrotowi.poket.ui

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

fun getTypeColor(type: String): String {
    return when (type.lowercase()) {
        "normal" -> "#A8A878"
        "fire" -> "#F08030"
        "water" -> "#6890F0"
        "grass" -> "#78C850"
        "electric" -> "#F8D030"
        "ice" -> "#98D8D8"
        "fighting" -> "#C03028"
        "poison" -> "#A040A0"
        "ground" -> "#E0C068"
        "flying" -> "#A890F0"
        "psychic" -> "#F85888"
        "bug" -> "#A8B820"
        "rock" -> "#B8A038"
        "ghost" -> "#705898"
        "dragon" -> "#7038F8"
        "steel" -> "#B8B8D0"
        "dark" -> "#705848"
        "fairy" -> "#EE99AC"
        else -> "#68A090" // Default color for unknown types
    }
}

fun getColor(colorString: String): Color {
    return Color(colorString.toColorInt())
}