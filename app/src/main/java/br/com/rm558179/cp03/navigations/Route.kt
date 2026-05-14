package br.com.rm558179.cp03.navigations

import br.com.rm558179.cp03.model.FiapFood
import kotlinx.serialization.Serializable

@Serializable
object FoodRoute

@Serializable
object HomeRoute

@Serializable
data class InfoFoodRoute(
    val food: FiapFood
)