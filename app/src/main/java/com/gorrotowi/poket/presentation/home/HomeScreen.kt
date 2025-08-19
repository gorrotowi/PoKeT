package com.gorrotowi.poket.presentation.home

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation3.runtime.NavKey
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.ui.list.PokemonItem
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object HomeScreenNav : NavKey

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onPokemonClick: (Int) -> Unit
) {

    LaunchedEffect(Unit) {
        viewModel.getPokemonList()
    }

    when (val state = viewModel.state) {
        is HomeState.Error -> {
            Text("Error, pokemon center is failing.")
        }

        is HomeState.Loading -> {
            Text("Loading pokedex...")
        }

        is HomeState.NoContent -> {
            Text("No pokedex content")
        }

        is HomeState.ShowList<List<PokeItem>> -> {
            LazyColumn {
                items(state.data.size) { index ->
                    val pokeItem = state.data[index]
                    PokemonItem(pokeItem) {
                        onPokemonClick(it)
                    }
                }
            }
        }
    }
}