package com.example.cursoandroidcompose.composables.features

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cursoandroidcompose.ui.theme.colorAppBackground
import com.example.cursoandroidcompose.ui.theme.colorPrimaryButton
import com.example.cursoandroidcompose.ui.theme.colorSecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(modifier: Modifier = Modifier,
               onIMCSelected:() -> Unit,
               onSettingSelected:()->Unit,
               onDogsSelected:()-> Unit) {
    Scaffold(modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text("App AristoDev")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorAppBackground,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
    },
        containerColor = colorAppBackground
        ) {
        paddingValues ->
        Column(modifier = modifier.padding(paddingValues).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            OutlinedButton(
                onClick = {
                onIMCSelected()
               },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colorPrimaryButton)
            ) {
                Text("IMC Calculator")
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = {
                onSettingSelected()

            }) {
                Text("Setting")
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = {
                onDogsSelected()
            }) {
                Text("Dogs")
            }
            Spacer(modifier = modifier.weight(1f))
            Text("Made with love by AristoDevs", color = colorSecondaryText)
        }
    }
}