package com.example.mycity.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.ui.graphics.vector.ImageVector

enum class SpotCategory(
    val title: String,
    val icon: ImageVector
) {
    RESTAURANTS("Рестораны", Icons.Filled.Restaurant),
    PARKS("Парки", Icons.Filled.Park),
    CAFES("Кофейни", Icons.Filled.LocalCafe),
    CINEMAS("Кинотеатры", Icons.Filled.Movie),
    MALLS("ТЦ", Icons.Filled.ShoppingBag)
}

data class CitySpot(
    val id: Int,
    val title: String,
    val address: String,
    val rating: String,
    val summary: String,
    @DrawableRes val photoRes: Int,
    val category: SpotCategory
)


