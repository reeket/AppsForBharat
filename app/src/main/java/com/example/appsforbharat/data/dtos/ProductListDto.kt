package com.example.appsforbharat.data.dtos

data class ProductListDto(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val thumbnail: String
)
