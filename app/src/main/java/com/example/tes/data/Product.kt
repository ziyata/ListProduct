package com.example.tes.data

data class Product(
    val id: String,
    val title: String,
    val imageUrl: String = "https://dummyimage.com/600x400/000/fff",
    val description: String
)