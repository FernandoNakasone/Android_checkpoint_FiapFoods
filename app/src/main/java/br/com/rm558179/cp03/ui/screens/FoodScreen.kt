package br.com.rm558179.cp03.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.rm558179.cp03.R
import br.com.rm558179.cp03.model.FiapFood
import br.com.rm558179.cp03.ui.theme.Cp03Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodScreen(
    fiapFood: FiapFood?,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Detalhe")
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if(fiapFood != null) {
                Image(
                    painter = painterResource(fiapFood.imageRes),
                    contentDescription = "foto da comida"
                )
                Text(
                    text = fiapFood.nome,
                    style =
                        MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color =
                        MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = fiapFood.descricao,
                    style =
                        MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color =
                        MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = fiapFood.preco,
                    style =
                        MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color =
                        MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
@Preview
@Composable
private fun FoodScreenPreview(modifier: Modifier = Modifier){
    Cp03Theme {
        FoodScreen(
            FiapFood("teste", R.drawable.temaki,"teste","R$4,00")
        ) { }
    }
}