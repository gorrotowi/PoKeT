package com.gorrotowi.poket.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: PokemonRepository,
) : ViewModel() {

    var state: HomeState<List<PokeItem>> by mutableStateOf(HomeState.Loading)
        private set

    fun getPokemonList() {
        viewModelScope.launch {
            repository.getPokemonList(10, 0)
                .catch {
                    state = HomeState.Error("Error")
                }
                .collect { result ->
                    state = when (result) {
                        is Result.Success<List<PokeItem>> -> {
                            if (result.data.isEmpty()) {
                                HomeState.NoContent("No content")
                            } else {
                                HomeState.ShowList(result.data)
                            }
                        }

                        Result.Loading -> {
                            HomeState.Loading
                        }

                        is Result.Error -> {
                            HomeState.Error(result.exception.message ?: "")
                        }
                    }
                }
        }
    }

}