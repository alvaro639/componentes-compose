package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaComponentes()
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaComponentes() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Componentes Compose") }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                Text("TEXT")
                Text("Hola Compose")
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("BUTTON")
                Button(onClick = { }) {
                    Text("Presionar")
                }
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("TEXTFIELD")

                var texto by remember { mutableStateOf("") }

                OutlinedTextField(
                    value = texto,
                    onValueChange = { texto = it },
                    label = { Text("Nombre") }
                )
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("CHECKBOX")

                var check by remember { mutableStateOf(false) }

                Row {
                    Checkbox(
                        checked = check,
                        onCheckedChange = { check = it }
                    )
                    Text("Aceptar")
                }
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("SWITCH")

                var activo by remember { mutableStateOf(false) }

                Switch(
                    checked = activo,
                    onCheckedChange = { activo = it }
                )
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("CARD")

                Card {
                    Text(
                        "Esto es una Card",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("IMAGE")

                Image(
                    painter = painterResource(id = R.drawable.androidlogo2),
                    contentDescription = "Imagen",
                    modifier = Modifier.size(80.dp)
                )
            }
        }
    }
}