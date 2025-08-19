package com.gorrotowi.poket.presentation.detail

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.gorrotowi.poket.domain.model.PokemonDetailEntity
import com.gorrotowi.poket.ui.InfoSize
import com.gorrotowi.poket.ui.PokeMeasures
import com.gorrotowi.poket.ui.Pokeball
import com.gorrotowi.poket.ui.PokemonHeader
import com.gorrotowi.poket.ui.TypeChip
import com.gorrotowi.poket.ui.list.StatItem
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data class DetailScreenNav(val id: Int? = null, val name: String? = null) : NavKey

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DetailScreen(
    id: Int? = null,
    name: String? = null,
    viewModel: DetailViewModel = koinViewModel()
) {

    LaunchedEffect(Unit) {
        val tag = id?.toString() ?: name ?: ""
        viewModel.getPokemonDetail(tag)
    }

    when (val state = viewModel.state) {
        is DetailScreenState.Error -> {
            Text("Error, pokemon center is failing.")
        }

        is DetailScreenState.Loading -> Pokeball(isLoader = true)
        is DetailScreenState.NoContent -> {
            Text("No pokedex content")
        }

        is DetailScreenState.ShowDetail<PokemonDetailEntity> -> PokemonDetail(state.data)
    }
}

@Composable
private fun PokemonDetail(pokemonDetailEntity: PokemonDetailEntity) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        PokemonHeader(
            pokemonDetailEntity.id,
            pokemonDetailEntity.name,
            pokemonDetailEntity.urlImage,
            pokemonDetailEntity.types
        )

        LazyRow(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            pokemonDetailEntity.types.forEach { type ->
                item {
                    TypeChip(type)
                }
            }
        }

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .border(2.dp, Color.LightGray, shape = RoundedCornerShape(16.dp))
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            InfoSize(PokeMeasures.Height(pokemonDetailEntity.height))
            Spacer(
                modifier = Modifier
                    .height(48.dp)
                    .width(1.dp)
                    .background(Color.LightGray)
            )
            InfoSize(PokeMeasures.Weight(pokemonDetailEntity.weight))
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
            items(pokemonDetailEntity.stats.size) { index ->
                val stat = pokemonDetailEntity.stats[index]
                StatItem(stat.name, stat.value)
            }
        }
    }
}

@Preview
@Composable
private fun DetailScreenPrev() {
    PokemonDetail(
        PokemonDetailEntity(
            id = 1,
            name = "bulbasaur",
            height = 7,
            weight = 69,
            types = listOf("grass", "poison"),
            stats = listOf(),
            urlImage = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/showdown/1.gif",
        )
    )
}
