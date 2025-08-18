package com.gorrotowi.poket.presentation.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.navigation3.runtime.NavKey
import coil3.compose.SubcomposeAsyncImage
import coil3.compose.SubcomposeAsyncImageContent
import com.gorrotowi.poket.ui.Pokeball
import kotlinx.serialization.Serializable

@Serializable
data class DetailScreenNav(val id: Int? = null, val name: String? = null) : NavKey

@Composable
fun DetailScreen(id: Int? = null, name: String? = null) {

    PokemonHeader(
        id ?: 0,
        name ?: "",
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"
    )
}

@Composable
fun PokemonHeader(id: Int, name: String, urlImage: String) {

    Box(
        modifier = Modifier
            .background(Color.Blue)
            .height(340.dp)
            .fillMaxWidth()
    ) {

        Text(
            modifier = Modifier
                .align(Alignment.TopEnd),
            fontSize = 142.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color("#50000000".toColorInt()),
            text = "#$id"
        )

        SubcomposeAsyncImage(
            modifier = Modifier
                .fillMaxSize(),
            model = urlImage,
            contentDescription = "",
            loading = {
                Pokeball(
                    modifier = Modifier
                        .size(24.dp),
                    isLoader = true
                )
            },
            success = { SubcomposeAsyncImageContent() },
            contentScale = ContentScale.Crop
        )
        Text(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 16.dp),
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            color = Color("#AA000000".toColorInt()),
            text = name
        )
    }

}


@Preview
@Composable
private fun PokemonHeaderPrev() {
    PokemonHeader(
        id = 1,
        name = "bulbasaur",
        urlImage = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"
    )
}