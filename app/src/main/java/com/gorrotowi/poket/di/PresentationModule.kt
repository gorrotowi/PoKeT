package com.gorrotowi.poket.di

import com.gorrotowi.poket.domain.repository.PokemonRepository
import com.gorrotowi.poket.presentation.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun provideHomeViewModel(repository: PokemonRepository): HomeViewModel {
    return HomeViewModel(repository)
}

val viewModelModule = module {
    viewModel { provideHomeViewModel(get()) }
}