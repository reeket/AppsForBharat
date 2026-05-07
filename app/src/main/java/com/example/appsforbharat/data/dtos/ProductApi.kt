package com.example.appsforbharat.data.dtos

import com.example.appsforbharat.util.Constants
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {

    @GET(Constants.GET_PRODUCTS)
    fun getProducts(
        @Query("limit")limit: Int = 20,
        @Query("skip")skip: Int = 0
    ) : ProductListDto

}