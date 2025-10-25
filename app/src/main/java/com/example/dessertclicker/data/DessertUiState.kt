package com.example.dessertclicker.data

import androidx.annotation.DrawableRes
import com.example.dessertclicker.R

data class DessertUiState(
    val revenue: Int = 0,
    val dessertsSold: Int = 0,
    @DrawableRes val currentDessertImageId: Int = R.drawable.cupcake,
    val currentDessertPrice: Int = 5,
    val currentDessertIndex: Int = 0
    )