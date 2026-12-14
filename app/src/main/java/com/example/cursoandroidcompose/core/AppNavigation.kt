package com.example.cursoandroidcompose.core

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.cursoandroidcompose.composables.features.imc.IMCResultScreen
import com.example.cursoandroidcompose.composables.features.imc.IMCScreen
import com.example.cursoandroidcompose.composables.features.MenuScreen
import com.example.cursoandroidcompose.composables.features.imc.settings.SettingsScreen

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Menu)
    NavDisplay(backStack, entryProvider = entryProvider {
        entry<Menu>{
            MenuScreen(
                modifier = Modifier.fillMaxWidth(),
                onIMCSelected = { backStack.add(IMC) },
                onSettingSelected = {backStack.add(Settings)},
                onDogsSelected = {backStack.add(Dogs)}
            )
        }

        entry<IMC>{
            IMCScreen(onResultSelected = { result ->
                backStack.add(IMCResult(result))
            }, onBackSelected = {backStack.removeLastOrNull()
            })
        }
        /* Quita la clave IMCResult de la pila de llamada para  mostrar
la pantalla anterior  que es la de menu  */
        entry<IMCResult>{
            data->
            IMCResultScreen (data.result, onBackSelected = {backStack.removeLastOrNull()})
        }
/* Quita la clave Settings de la pila de llamada para  mostrar
la pantalla anterior  que es la de menu  */
        entry <Settings>{
            SettingsScreen(onBackSelected = {backStack.removeLastOrNull()})
        }

        entry<Dogs> {
            DogsScreen(onBackSelected = {backStack.removeLastOrNull()})
        }
    })
}