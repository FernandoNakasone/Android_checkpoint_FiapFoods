package br.com.rm558179.cp03.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import br.com.rm558179.cp03.model.FiapFood

@Composable
fun FiapFoodCard(
    fiapFood: FiapFood,
    onClick: (FiapFood) -> Unit
) {

    Card(
        shape = CircleShape,
        modifier = Modifier.size(100.dp)
            .clickable { onClick.invoke(fiapFood) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painter = painterResource(fiapFood.imageRes),contentDescription = "foto da comida")
            Text(fiapFood.nome, textAlign = TextAlign.Center)
            Text(fiapFood.descricao)
            Text(fiapFood.preco)
        }
    }

}