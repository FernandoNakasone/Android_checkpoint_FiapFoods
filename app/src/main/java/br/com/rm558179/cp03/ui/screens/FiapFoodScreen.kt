package br.com.rm558179.cp03.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.rm558179.cp03.model.FiapFood
import br.com.rm558179.cp03.repository.getAllFiapFood
import br.com.rm558179.cp03.ui.components.FiapFoodCardList
import br.com.rm558179.cp03.ui.components.FiapFoodTopBar

@Composable
fun FiapFoodScreen(modifier: Modifier = Modifier){

    val fiapFoodState by remember { mutableStateOf(getAllFiapFood()) }

    Scaffold(
        topBar = { FiapFoodTopBar(
            actions = {
                IconButton(onClick = {}){
                    Icon(Icons.Default.Search, contentDescription = "Pesquisa")
                }
                IconButton(onClick = {}){
                    Icon(Icons.Default.Notifications, contentDescription = "Notificações")
                }
            }
        )
        }
    ) {
            innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ){
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                    items(fiapFoodState) {
                        FiapFoodCardList(it)
                    }
            }
            }
        }
    }