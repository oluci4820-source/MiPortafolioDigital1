package com.jhonny.miportafoliodigital.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaPrincipal() {
    var opcionSeleccionada by remember { mutableStateOf("PERFIL") }

    Row(modifier = Modifier.fillMaxSize()) {
        // Menú lateral mejorado
        MenuLateral(
            modifier = Modifier.weight(0.3f),
            opcionSeleccionada = opcionSeleccionada,
            onOpcionSeleccionada = { opcionSeleccionada = it }
        )

        // Contenido principal
        Box(
            modifier = Modifier
                .weight(0.7f)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (opcionSeleccionada) {
                "PERFIL" -> FragmentoPerfil()
                "FOTOS" -> FragmentoFotos()
                "VIDEO" -> FragmentoVideo()
                "WEB" -> FragmentoWeb()
                "BOTONES" -> FragmentoBotones()
                else -> FragmentoPerfil()
            }
        }
    }
}

@Composable
fun MenuLateral(
    modifier: Modifier = Modifier,
    opcionSeleccionada: String,
    onOpcionSeleccionada: (String) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.tertiary
                    )
                )
            )
            .padding(16.dp)
    ) {
        // Header del menú
        Text(
            text = "Mi Portafolio",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp, top = 16.dp)
        )

        // Items del menú
        val menuItems = listOf(
            MenuItem("PERFIL", "", Icons.Default.Person),
            MenuItem("FOTOS", "️", Icons.Default.AccountCircle),
            MenuItem("VIDEO", "", Icons.Default.PlayArrow),
            MenuItem("WEB", "", Icons.Default.Share),
            MenuItem("BOTONES", "", Icons.Default.Star)
        )

        menuItems.forEach { item ->
            MenuItem(
                item = item,
                isSelected = opcionSeleccionada == item.id,
                onItemClick = onOpcionSeleccionada
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Footer del menú
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "Politécnico Grancolombiano",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

data class MenuItem(
    val id: String,
    val title: String,
    val icon: ImageVector
)

@Composable
fun MenuItem(
    item: MenuItem,
    isSelected: Boolean,
    onItemClick: (String) -> Unit
) {
    val backgroundColor = if (isSelected) {
        Color.White.copy(alpha = 0.2f)
    } else {
        Color.Transparent
    }

    val textColor = if (isSelected) Color.White else Color.White.copy(alpha = 0.8f)

    Card(
        onClick = { onItemClick(item.id) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = item.title,
                color = textColor,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                fontSize = 14.sp
            )
        }
    }
}