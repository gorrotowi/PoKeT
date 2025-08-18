package com.gorrotowi.poket.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.domain.repository.PokemonRepository
import com.gorrotowi.poket.presentation.HomeState
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: PokemonRepository,
) : ViewModel() {

    var sstate: HomeState<List<PokeItem>> by mutableStateOf(HomeState.Loading)
        private set

    fun getPokemonList() {
        viewModelScope.launch {
            repository.getPokemonList(10, 0)
                .catch {

                }
                .collect { result ->
                    when (result) {
                        is Result.Success<List<PokeItem>> -> {
                            _state.value = HomeState.ShowList(result.data)
                        }

                        Result.Loading -> {
                            _state.value = HomeState.Loading
                        }

                        is Result.Error -> {

                        }
                    }
                }
        }
    }
}