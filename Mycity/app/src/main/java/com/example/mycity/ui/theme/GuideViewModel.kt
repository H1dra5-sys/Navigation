package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.SpotsRepository
import com.example.mycity.model.CitySpot
import com.example.mycity.model.SpotCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class GuideUiState(
    val activeCategory: SpotCategory = SpotCategory.RESTAURANTS,
    val activeSpot: CitySpot = SpotsRepository.getByCategory(SpotCategory.RESTAURANTS).first()
)

class GuideViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GuideUiState())
    val uiState: StateFlow<GuideUiState> = _uiState.asStateFlow()

    fun selectCategory(category: SpotCategory) {
        val firstInCategory = SpotsRepository.getByCategory(category).first()
        _uiState.update {
            it.copy(
                activeCategory = category,
                activeSpot = firstInCategory
            )
        }
    }

    fun selectSpot(spot: CitySpot) {
        _uiState.update { it.copy(activeSpot = spot) }
    }
}
