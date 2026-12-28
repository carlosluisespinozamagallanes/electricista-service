package com.example.electricista.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.electricista.R
import com.example.electricista.data.model.Servicio
import com.example.electricista.viewmodel.AppViewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiciosScreen(
    onBack: () -> Unit,
    onBook: (Servicio) -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val cs = MaterialTheme.colorScheme
    val query by remember { mutableStateOf("") }

    val filtered by remember(query) {
        derivedStateOf {
            // Servicios de ejemplo estáticos (se sincronizarían con Room en producción)
            listOf(
                Servicio(id = 1, titulo = stringResource(id = R.string.service_repair), descripcion = "Detección y reparación de fallas eléctricas en el hogar.", precioDesde = 25.0, duracionMinutos = 60, categoria = "Reparación"),
                Servicio(id = 2, titulo = stringResource(id = R.string.service_installation), descripcion = "Instalación completa de tablero con disyuntores.", precioDesde = 120.0, duracionMinutos = 180, categoria = "Instalación"),
                Servicio(id = 3, titulo = stringResource(id = R.string.service_maintenance), descripcion = "Revisión general de cableado y contactos.", precioDesde = 40.0, duracionMinutos = 90, categoria = "Mantenimiento"),
                Servicio(id = 4, titulo = stringResource(id = R.string.service_inspection), descripcion = "Certificación de instalaciones residenciales.", precioDesde = 60.0, duracionMinutos = 120, categoria = "Inspección")
            ).filter { servicio ->
                query.isBlank() || servicio.titulo.lowercase().contains(query.lowercase())
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(id = R.string.catalog_title)) },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBack) {
                        IconBack()
                    }
                },
                colors = MaterialTheme.topAppBarColors()
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* filtro */ }) {
                androidx.compose.material3.Icon(
                    imageVector = androidx.compose.material.icons.Icons.Default.FilterList,
                    contentDescription = null
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            TextField(
                value = query,
                onValueChange = { query = it },
                label = { Text(text = stringResource(id = R.string.search_services)) },
                leadingIcon = {
                    androidx.compose.material3.Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Text),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(items = filtered, key = { it.id }) { servicio ->
                    ServicioCard(
                        servicio = servicio,
                        onClick = { onBook(servicio) }
                    )
                }
            }
        }
    }
}

@Composable
private fun IconBack() {
    androidx.compose.material3.Icon(
        imageVector = Icons.Default.ArrowBack,
        contentDescription = null
    )
}

@Composable
private fun ServicioCard(servicio: Servicio, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = servicio.titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(4.dp)
            Text(
                text = servicio.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            RowMeta(label = stringResource(id = R.string.price_from, servicio.precioDesde.toString()), value = "")
            RowMeta(label = stringResource(id = R.string.duration), value = "${servicio.duracionMinutos} min")
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cs.primary)
            ) {
                Text(text = stringResource(id = R.string.book_now))
            }
        }
    }
}

@Composable
private fun Spacer(height: Dp) = androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(height))

@Composable
private fun RowMeta(label: String, value: String) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = value, style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.weight(1f))
    }
}
