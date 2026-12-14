package com.example.cursoandroidcompose.composables.features.dogs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.cursoandroidcompose.R
import com.example.cursoandroidcompose.ui.theme.colorAppBackground
import com.example.cursoandroidcompose.ui.theme.colorControl
import com.example.cursoandroidcompose.ui.theme.colorSecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogsScreen(onBackSelected: () -> Unit) {
    var query by remember {
        mutableStateOf("")
    }
    var isloading by remember {
        mutableStateOf(true)
    }
    var error by remember {
        mutableStateOf<String?>(null)
    }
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
            DogSearchBar(
                query,
                onValueChanged = {
                    query = it
                }
            )
            Spacer(Modifier.height(32.dp))
            when {
                isloading-> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = colorControl)
                    }
                }
                error!=null-> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(error.orEmpty(), color = colorSecondaryText)
                    }
                }
                else->{

                }
            }
        }
    }
}

@Composable
fun DogSearchBar(
    query: String,
    onValueChanged: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onValueChanged,
        placeholder = {Text("Busca perro/s")},
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = colorSecondaryText,
            unfocusedTextColor = colorSecondaryText,
            cursorColor = colorControl
        )
    )

}