package br.com.rm558179.cp03.repository

import br.com.rm558179.cp03.R
import br.com.rm558179.cp03.model.FiapFood

fun getAllFiapFood() : List<FiapFood> {
    return listOf(
        FiapFood("Copo de água", R.drawable.copodeagua,"Copo de agua","R$2,00"),
        FiapFood("Coxinha", R.drawable.coxinha,"Coxinha","R$7,00"),
        FiapFood("Batata frita", R.drawable.frenchfries,"Batata frita","R$7,00"),
        FiapFood("Garrafa de água", R.drawable.garrafadeagua,"Garrafa de água","R$4,00"),
        FiapFood("Hamburguer de queijo", R.drawable.hamburguerdequeijo,"Hamburguer de queijo","R$15,00"),
        FiapFood("Frango frito", R.drawable.jerkchicken,"Frango frito","R$15,00"),
        FiapFood("Pastel", R.drawable.pastelaria,"Pastel","R$10,00"),
        FiapFood("Pizza", R.drawable.pizza,"Pizza","R$10,00"),
        FiapFood("Salada", R.drawable.salada,"Salada","R$10,00"),
        FiapFood("Esfirra", R.drawable.sfiha,"Esfirra","R$10,00"),
        FiapFood("Soda", R.drawable.soda,"Soda","R$5,00"),
        FiapFood("Sopro", R.drawable.sopro,"Sopro","R$5,00"),
        FiapFood("Sushi", R.drawable.sushi,"Sushi","R$25,00"),
        FiapFood("Sushi", R.drawable.sushi1,"Sushi1","R$25,00"),
        FiapFood("Temaki", R.drawable.temaki,"Temaki","R$25,00"),
    )
}