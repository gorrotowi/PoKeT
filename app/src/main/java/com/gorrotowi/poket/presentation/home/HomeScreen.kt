package com.gorrotowi.poket.presentation.home

import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.ui.list.PokemonItem
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
object HomeScreen

@Composable
fun HomeScreen(viewModel: HomeViewModel = koinViewModel()) {

    LaunchedEffect(Unit) {
        viewModel.getPokemonList()
    }

    when (val state = viewModel.state) {
        is HomeState.Error -> {
            Log.e("HomeScreen", "HomeScreen Error: ${state.message}")
            Text("Error, pokemon center is failing.")
        }

        is HomeState.Loading -> {
            Log.e("HomeScreen", "HomeScreen: Loading")
            Text("Loading pokedex...")
        }

        is HomeState.NoContent -> {
            Log.e("HomeScreen", "HomeScreen NO Content: ${state.message}")
            Text("No pokedex content")
        }

        is HomeState.ShowList<List<PokeItem>> -> {
            Log.e("HomeScreen", "HomeScreen LOADED: ${state.data}")
            LazyColumn {
                items(state.data.size) { index ->
                    val pokeItem = state.data[index]
                    Log.e("HomeScreen", "HomeScreen: $pokeItem")
                    PokemonItem(pokeItem) {
                        Log.e("HomeScreen", "HomeScreen: $it")
                    }
                }
            }
        }
    }
}