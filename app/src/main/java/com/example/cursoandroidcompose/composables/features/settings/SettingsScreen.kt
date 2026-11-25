package com.example.cursoandroidcompose.composables.features.imc.settings

import android.R.attr.onClick
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.cursoandroidcompose.ui.theme.colorBackgroundComponent
import com.example.cursoandroidcompose.ui.theme.colorSecondaryText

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
        ) {
            Text(
                "Cuenta",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colorSecondaryText
            )
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorBackgroundComponent
                )
            ) {

                TextField(
                    value = "ARIS",
                    onValueChange = {}
                )
            }
            Spacer(modifier = Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorBackgroundComponent
                ),
            ){
                Column(){
                    Switch(checked= true, onCheckedChange = {})
                    Switch(checked= false, onCheckedChange = {})
                    Switch(checked= true, onCheckedChange = {})


                }
            }
            Spacer(modifier= Modifier.height(32.dp))
            Button(onClick = {}) { Text("RESTABLECER AJUSTES")
        }

        }

    }
}