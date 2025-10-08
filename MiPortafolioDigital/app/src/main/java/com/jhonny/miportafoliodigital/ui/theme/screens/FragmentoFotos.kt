package com.jhonny.miportafoliodigital.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberImagePainter

val proyectosConImagenes = listOf(
    Proyecto(
        nombre = "Mi Portafolio Digital",
        imagenUrl = "https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=400",
        descripcion = "App desarrollada en Kotlin con Jetpack Compose"
    ),
    Proyecto(
        nombre = "App de Tareas",
        imagenUrl = "https://images.unsplash.com/photo-1611224923853-80b023f02d71?w=400",
        descripcion = "Sistema de gestión de tareas diarias"
    ),
    Proyecto(
        nombre = "Calculadora",
        imagenUrl = "https://images.unsplash.com/photo-1587145820266-a5951ee6f620?w=400",
        descripcion = "Calculadora con operaciones básicas"
    ),
    Proyecto(
        nombre = "App del Clima",
        imagenUrl = "https://images.unsplash.com/photo-1504608524841-42fe6f032b4b?w=400",
        descripcion = "Aplicación meteorológica en tiempo real"
    ),
    Proyecto(
        nombre = "Notas Rápidas",
        imagenUrl = "https://images.unsplash.com/photo-1515378791036-0648a3ef77b2?w=400",
        descripcion = "Tomar notas y recordatorios importantes"
    )
)

data class Proyecto(
    val nombre: String,
    val imagenUrl: String,
    val descripcion: String
)

@Composable
fun FragmentoFotos() {
    var proyectoSeleccionado by remember { mutableStateOf<Proyecto?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Mostrar descripción si hay un proyecto seleccionado
        proyectoSeleccionado?.let { proyecto ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = proyecto.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Blue
                    )
                    Text(
                        text = proyecto.descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        // Lista de proyectos con imágenes
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(proyectosConImagenes) { proyecto ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .padding(8.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = rememberImagePainter(
                                data = proyecto.imagenUrl,
                                builder = {
                                    crossfade(true)
                                }
                            ),
                            contentDescription = "Imagen de ${proyecto.nombre}",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        // Texto superpuesto en la imagen
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Text(
                                text = proyecto.nombre,
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}