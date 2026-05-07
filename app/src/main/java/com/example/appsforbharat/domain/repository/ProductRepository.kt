package com.example.appsforbharat.domain.repository

import com.example.appsforbharat.data.dtos.ProductListDto

interface ProductRepository {

    suspend fun getProducts() : ProductListDto

}