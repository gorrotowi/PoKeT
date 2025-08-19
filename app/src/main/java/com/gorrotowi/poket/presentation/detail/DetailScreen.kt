package com.gorrotowi.poket.presentation.detail

import android.annotation.SuppressLint
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.gorrotowi.poket.ui.InfoSize
import com.gorrotowi.poket.ui.PokeMeasures
import com.gorrotowi.poket.ui.PokemonHeader
import com.gorrotowi.poket.ui.list.StatItem
import kotlinx.serialization.Serializable

@Serializable
data class DetailScreenNav(val id: Int? = null, val name: String? = null) : NavKey

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DetailScreen(
    id: Int? = null,
    name: String? = null,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        PokemonHeader(
            id ?: 0,
            name ?: "",
            "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"
        )
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .border(2.dp, Color.LightGray, shape = RoundedCornerShape(16.dp))
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            InfoSize(PokeMeasures.Height(7))
            Spacer(
                modifier = Modifier
                    .height(48.dp)
                    .width(1.dp)
                    .background(Color.LightGray)
            )
            InfoSize(PokeMeasures.Weight(69))
        }

        Text(
            modifier = Modifier.padding(16.dp),
            text = "Pokemon Stats",
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 120.dp),
        ) {
            items(6) {
                StatItem("hp", 45)
            }
        }
    }
}

@SuppressLint("DefaultLocale")
private fun Int.toReadableWeight(): String {
    return String.format("%.1f Kg", this / 10.0)
}

@SuppressLint("DefaultLocale")
private fun Int.toReadableHeight(): String {
    return String.format("%.1f m", this / 10.0)
}

@Preview
@Composable
private fun DetailScreenPrev() {
    DetailScreen(
        id = 1, name = "bulbasaur"
    )
}

@Preview
@Composable
private fun PokemonHeaderPrev() {
    PokemonHeader(
        id = 1,
        name = "bulbasaur",
        urlImage = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/showdown/6.gif"
    )
}