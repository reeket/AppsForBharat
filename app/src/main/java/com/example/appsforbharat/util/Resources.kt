package com.example.appsforbharat.util

sealed interface Resources<out T> {
    data object Loading : Resources<Nothing>
    data class Error(val errorMessage: String) : Resources<Nothing>
    data class Success<out T>(val data: T) : Resources<T>
}