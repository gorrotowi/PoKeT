package com.gorrotowi.poket.presentation.detail

sealed class DetailScreenState<out T> {
    data class ShowDetail<T>(val data: T) : DetailScreenState<T>()
    data class NoContent(val message: String) : DetailScreenState<Nothing>()
    object Loading : DetailScreenState<Nothing>()
    data class Error(val message: String) : DetailScreenState<Nothing>()
}