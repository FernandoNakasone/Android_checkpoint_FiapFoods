package br.com.rm558179.cp03.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import br.com.rm558179.cp03.model.FiapFood
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment

@Composable
fun FiapFoodCardList(
    fiapFood: FiapFood,
){
    Card( modifier = Modifier
        .fillMaxWidth()
        .padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment =
                    Alignment.CenterVertically
            ){
                Column(
                    modifier = Modifier.weight(1f),
                    Arrangement.spacedBy(16.dp),
                ) {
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
                }
            }
        }
}