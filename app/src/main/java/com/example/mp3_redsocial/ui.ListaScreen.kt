package com.example.mp3_redsocial.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.mp3_redsocial.data.Publicacion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(
    publicaciones: List<Publicacion>,
    onNueva: () -> Unit,
    onEliminar: (Publicacion) -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Red Social Local") }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onNueva) { Text("+ Nueva") }
        }
    ) { padding ->
        if (publicaciones.isEmpty()) {
            Box(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Aún no hay publicaciones.\nToca \"+ Nueva\" para crear una.",
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(publicaciones, key = { it.id }) { pub ->
                    TarjetaPublicacion(pub, onEliminar = { onEliminar(pub) })
                }
            }
        }
    }
}

@Composable
private fun TarjetaPublicacion(publicacion: Publicacion, onEliminar: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column {
            if (publicacion.fotoUri != null) {
                AsyncImage(
                    model = publicacion.fotoUri,
                    contentDescription = publicacion.titulo,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(200.dp)
                )
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    publicacion.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(publicacion.descripcion, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        formatearFecha(publicacion.fecha),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onEliminar) { Text("Eliminar") }
                }
            }
        }
    }
}