package com.gorrotowi.poket.presentation.home

sealed class HomeState<out T> {
    data class ShowList<T>(val data: T) : HomeState<T>()
    data class NoContent(val message: String) : HomeState<Nothing>()
    object Loading : HomeState<Nothing>()

    data class Error(val message: String) : HomeState<Nothing>()
}