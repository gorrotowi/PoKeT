package com.gorrotowi.poket.presentation.home

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.ui.Pokeball
import com.gorrotowi.poket.ui.list.PokemonItem
import kotlinx.coroutines.delay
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
    val searchQueryState = viewModel.searchQueryState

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
            ListPokeContent(
                state = state,
                searchQueryState = searchQueryState,
                onPokemonClick = onPokemonClick,
                onSearch = viewModel::searchPokemon
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ListPokeContent(
    state: HomeState.ShowList<List<PokeItem>>,
    searchQueryState: List<PokeItem>,
    onPokemonClick: (Int) -> Unit,
    onSearch: (String) -> Unit,
) {

    Column(Modifier.fillMaxSize()) {
        var searchQuery by remember { mutableStateOf("") }
        var active by remember { mutableStateOf(false) }

        LaunchedEffect(searchQuery) {
            delay(300L)
            onSearch(searchQuery)
        }

        SearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            onSearch = { active = false }, // Handle search submission
            active = active,
            onActiveChange = { active = it }, // Handle expansion/collapse
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            placeholder = { Text("Search by name or ID") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = "Search Icon"
                )
            },
            content = {
                if (searchQueryState.isNotEmpty()) {
                    PokemonItem(searchQueryState[0]) {
                        onPokemonClick(it)
                    }
                }
            }
        )

        if (state.data.isEmpty() && searchQuery.isNotEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("No results found for \"$searchQuery\"")
            }
        } else {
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