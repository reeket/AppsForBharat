package com.example.appsforbharat.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appsforbharat.data.dtos.Product
import com.example.appsforbharat.domain.usecasses.ProductListUseCases
import com.example.appsforbharat.util.Resources
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(productListUseCases: ProductListUseCases) :
    ViewModel() {

    val uiState: StateFlow<ProductListUiState> = productListUseCases().map { result ->

        when (result) {
            is Resources.Success -> {
                ProductListUiState(
                    data = result.data.products,
                    isLoading = false
                )
            }

            is Resources.Error -> {
                ProductListUiState(
                    error = result.errorMessage,
                    isLoading = false
                )
            }

            is Resources.Loading -> {
                ProductListUiState(isLoading = true)
            }
        }

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ProductListUiState()
    )

}

data class ProductListUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val data: List<Product> = emptyList()
)