package com.gorrotowi.poket.presentation.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gorrotowi.poket.domain.Result
import com.gorrotowi.poket.domain.model.PokemonDetailEntity
import com.gorrotowi.poket.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repository: PokemonRepository,
) : ViewModel() {

    var state: DetailScreenState<PokemonDetailEntity> by mutableStateOf(DetailScreenState.Loading)
        private set

    fun getPokemonDetail(tag: String) {
        viewModelScope.launch {
            repository.getPokemonDetail(tag)
                .catch {
                    state = DetailScreenState.Error("Error")
                }
                .collect { result ->
                    state = when (result) {
                        is Result.Success<PokemonDetailEntity> -> DetailScreenState.ShowDetail(
                            result.data
                        )

                        Result.Loading -> DetailScreenState.Loading
                        is Result.Error -> DetailScreenState.Error(result.exception.message ?: "")
                    }
                }
        }
    }
}