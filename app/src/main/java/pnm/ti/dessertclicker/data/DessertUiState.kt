package pnm.ti.dessertclicker.data

import androidx.annotation.DrawableRes
import pnm.ti.dessertclicker.data.Datasource.dessertList

data class DessertUiState(
    val currentDessertIndex: Int = 0,
    val dessertsSold: Int = 0,
    val revenue: Int = 0
) {
    // Computed properties - otomatis update!
    val currentDessertPrice: Int
        get() = dessertList[currentDessertIndex].price

    @get:DrawableRes
    val currentDessertImageId: Int
        get() = dessertList[currentDessertIndex].imageId
}