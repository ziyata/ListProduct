package com.example.tes.presentation.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.tes.data.Product
import com.example.tes.data.ProductDummy

class ProductViewModel: ViewModel() {

    private val allProduct = ProductDummy.products
    private val _product = MutableLiveData<List<Product>>()
    val product = _product
    private var currentPage = 0
    private val limit = 10

    init {
        loadMore()
    }

    fun loadMore() {
        val start = currentPage * limit
        val end = minOf(start + limit,
            allProduct.size)

        if (start < end){
            _product.value = _product.value.orEmpty() + allProduct.subList(start,end)
            currentPage++
        }
    }
}