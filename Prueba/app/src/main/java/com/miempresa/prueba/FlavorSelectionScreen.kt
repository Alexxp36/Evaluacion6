package com.miempresa.prueba // Asegúrate que el package sea el mismo que MainActivity.kt

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack // Importación corregida para el ícono de flecha
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.miempresa.prueba.ui.theme.PruebaTheme // Asegúrate que esta importación sea correcta

@OptIn(ExperimentalMaterial3Api::class) // Necesario para TopAppBar y Card
@Composable
fun FlavorSelectionScreen(navController: NavController, modifier: Modifier = Modifier) {
    val flavors = listOf("Chocolate", "Vainilla", "Fresa", "Limón", "Red Velvet")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Elige un Sabor") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) { // Acción para volver atrás
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors( // Colores opcionales para la TopAppBar
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding) // Aplica el padding del Scaffold
                .padding(16.dp), // Padding adicional para el contenido de la lista
            verticalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre cada item de la lista
        ) {
            items(flavors) { flavor ->
                FlavorItem(flavorName = flavor, onFlavorSelected = { selectedFlavor ->
                    // Acción cuando se selecciona un sabor
                    println("$selectedFlavor seleccionado")
                    // Aquí podrías, por ejemplo, pasar el sabor seleccionado de vuelta a MainScreen
                    // navController.previousBackStackEntry?.savedStateHandle?.set("selectedFlavor", selectedFlavor)
                    // navController.popBackStack() // Vuelve a la pantalla anterior
                })
            }
        }
    }
}

@Composable
fun FlavorItem(flavorName: String, onFlavorSelected: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onFlavorSelected(flavorName) }, // Hace que toda la tarjeta sea clickeable
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) // Añade una ligera sombra a la tarjeta
    ) {
        Text(
            text = flavorName,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .padding(16.dp) // Padding dentro de la tarjeta
                .fillMaxWidth() // Asegura que el texto también ocupe el ancho para centrarlo si es necesario
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FlavorSelectionScreenPreview() {
    PruebaTheme {
        FlavorSelectionScreen(navController = rememberNavController())
    }
}
