package com.example.dessertclicker.model

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.data.DessertUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DessertViewModel: ViewModel() {
    private val desserts = Datasource.dessertList
    private val _uiState = MutableStateFlow(
        DessertUiState(
            currentDessertPrice = desserts[0].price,
            currentDessertImageId = desserts[0].imageId
        )
    )

    val uiState: StateFlow<DessertUiState> = _uiState.asStateFlow()

    public fun onDessertClick(){
        val currentState = _uiState.value
        val newRevenue= currentState.revenue + currentState.currentDessertPrice
        val newDessertSold=currentState.dessertsSold + 1
        val nextDessert= determineDessertToShow(desserts, newDessertSold)

        _uiState.value = currentState.copy(
            revenue = newRevenue,
            dessertsSold = newDessertSold,
            currentDessertPrice = nextDessert.price,
            currentDessertImageId = nextDessert.imageId
        )
    }
    fun determineDessertToShow(desserts: List<Dessert>, dessertsSold: Int): Dessert
    {
        var dessertToShow = desserts.first()
        for (dessert in desserts) {
            if (dessertsSold >= dessert.startProductionAmount) {
                dessertToShow = dessert
            } else {
                // The list of desserts is sorted by startProductionAmount. As you sell more desserts,
                // you'll start producing more expensive desserts as determined by startProductionAmount
                // We know to break as soon as we see a dessert who's "startProductionAmount" is greater
                // than the amount sold.
                break
            }
        }

        return dessertToShow
    }
}