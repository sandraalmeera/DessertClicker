package pnm.ti.dessertclicker.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import pnm.ti.dessertclicker.data.Datasource.dessertList
import pnm.ti.dessertclicker.data.DessertUiState

class DessertViewModel : ViewModel() {

    private val _dessertUiState = MutableStateFlow(DessertUiState())
    val dessertUiState: StateFlow<DessertUiState> = _dessertUiState.asStateFlow()

    fun onDessertClicked() {
        _dessertUiState.update { currentState ->
            val newDessertsSold = currentState.dessertsSold + 1
            val newRevenue = currentState.revenue + currentState.currentDessertPrice
            val newDessertIndex = determineDessertIndex(newDessertsSold)

            currentState.copy(
                dessertsSold = newDessertsSold,
                revenue = newRevenue,
                currentDessertIndex = newDessertIndex
                // currentDessertPrice dan currentDessertImageId
                // OTOMATIS update lewat computed properties!
            )
        }
    }

    private fun determineDessertIndex(dessertsSold: Int): Int {
        var dessertIndex = 0
        for (index in dessertList.indices) {
            if (dessertsSold >= dessertList[index].startProductionAmount) {
                dessertIndex = index
            } else {
                break
            }
        }
        return dessertIndex
    }
}