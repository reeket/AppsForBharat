package com.example.appsforbharat.domain.usecasses

import com.example.appsforbharat.data.dtos.ProductListDto
import com.example.appsforbharat.domain.repository.ProductRepository
import com.example.appsforbharat.util.Resources
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ProductListUseCases @Inject constructor(val productRepository: ProductRepository) {

    operator fun invoke() : Flow<Resources<ProductListDto>> = flow {
        try {
            emit(Resources.Loading)
            val products = productRepository.getProducts()
            emit(Resources.Success(products))
        }catch (e: Exception){
            emit(Resources.Error(e.localizedMessage ?: "Unexpected Error"))
        }
    }

}