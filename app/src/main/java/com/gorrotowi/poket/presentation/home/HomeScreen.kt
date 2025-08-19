package com.gorrotowi.poket.presentation.home

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.ui.Pokeball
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
            MaxFillColumn {
                Text("Error, pokemon center is failing.")
                Button(onClick = {
                    viewModel.getPokemonList()
                }) {
                    Text("Retry")
                }
            }
        }

        is HomeState.Loading -> {
            MaxFillColumn {
                Pokeball(modifier = Modifier.size(96.dp), isLoader = true)
                Text("Loading pokedex...")
            }
        }

        is HomeState.NoContent -> {
            MaxFillColumn {
                Text("No pokedex content")
                Button(onClick = {
                    viewModel.getPokemonList()
                }) {
                    Text("Retry")
                }
            }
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

@Composable
fun MaxFillColumn(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        content()
    }
}