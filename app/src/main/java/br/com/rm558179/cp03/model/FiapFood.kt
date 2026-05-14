package br.com.rm558179.cp03.model

import androidx.annotation.DrawableRes
import br.com.rm558179.cp03.R

class FiapFood (
    val nome: String,
    @DrawableRes var imageRes: Int = R.drawable.ic_launcher_background,
    val descricao: String,
    val preco: String
)