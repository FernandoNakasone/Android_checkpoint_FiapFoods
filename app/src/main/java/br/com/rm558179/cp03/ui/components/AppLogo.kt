package br.com.rm558179.cp03.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun AppLogo(){
    Text("FiapFood",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
}
