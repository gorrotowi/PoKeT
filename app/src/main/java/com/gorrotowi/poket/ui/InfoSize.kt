package com.gorrotowi.poket.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun InfoSize(pokeMeasures: PokeMeasures) {
    val (measure, value) = when (pokeMeasures) {
        is PokeMeasures.Height -> Pair("Height:\n", pokeMeasures.toReadableHeight())
        is PokeMeasures.Weight -> Pair("Weight:\n", pokeMeasures.toReadableWeight())
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = measure,
            fontWeight = FontWeight.Light,
            fontSize = 16.sp
        )
        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
    }
}

sealed class PokeMeasures(val value: Int) {
    data class Height(val height: Int) : PokeMeasures(height) {
        @SuppressLint("DefaultLocale")
        fun toReadableHeight(): String {
            return String.format("%.1f m", height / 10.0)
        }
    }

    data class Weight(val weight: Int) : PokeMeasures(weight) {
        @SuppressLint("DefaultLocale")
        fun toReadableWeight(): String {
            return String.format("%.1f Kg", weight / 10.0)
        }
    }
}
