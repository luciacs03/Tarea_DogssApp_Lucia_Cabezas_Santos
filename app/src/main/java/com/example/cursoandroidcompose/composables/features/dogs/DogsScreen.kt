package com.example.cursoandroidcompose.composables.features.dogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.cursoandroidcompose.R
import com.example.cursoandroidcompose.ui.theme.colorAppBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogsScreen(onBackSelected: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Busca tu perro")
                },
                navigationIcon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_back),
                        contentDescription = "Fecha de ir atras: MenuScreen"

                        )
                    }
                )
            }, containerColor = colorAppBackground
    ) {
        paddingValues ->
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(paddingValues)
            .padding(16.dp)) {
            DogSearchBar()
        }
    }
}

@Composable
fun DogSearchBar() {}