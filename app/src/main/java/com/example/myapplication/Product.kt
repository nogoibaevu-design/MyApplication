package com.example.myapplication.model

import java.io.Serializable

data class Product(
    val name: String,
    val price: Int,
    val description: String
) : Serializable