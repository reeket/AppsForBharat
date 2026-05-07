package com.example.appsforbharat.data.repositpryImpl

import com.example.appsforbharat.data.dtos.ProductApi
import com.example.appsforbharat.data.dtos.ProductListDto
import com.example.appsforbharat.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(val productApi: ProductApi) : ProductRepository {
    override suspend fun getProducts() :  ProductListDto{
        return productApi.getProducts()
    }
}