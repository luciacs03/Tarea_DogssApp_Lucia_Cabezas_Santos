package com.example.cursoandroidcompose.composables.features.imc.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
@Preview
@Composable
fun SettingsScreen(modifier: Modifier = Modifier,
                   onBackSelected: () -> Unit = {}) {
    Scaffold( ) {
        paddingValues ->
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(paddingValues) // padding del scaffold
            .padding(16.dp)
        ) { }
    }
}