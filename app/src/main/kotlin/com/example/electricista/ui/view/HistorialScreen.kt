package com.example.electricista.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.electricista.R
import com.example.electricista.data.model.Cita
import com.example.electricista.data.model.Usuario
import com.example.electricista.viewmodel.AppViewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.History

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(
    usuario: Usuario?,
    onBack: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val cs = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(id = R.string.history_title)) },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBack) {
                        androidx.compose.material3.Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                colors = MaterialTheme.topAppBarColors()
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(
                    items = listOf(
                        Cita(
                            id = 1,
                            clienteId = usuario?.id ?: 1,
                            servicioId = 1,
                            servicioTitulo = stringResource(id = R.string.service_repair),
                            fecha = "15/01/2024",
                            hora = "10:00",
                            direccion = "Av. Siempre Viva 123",
                            notas = "Falla en la cocina",
                            estado = "completado",
                            total = 25.0
                        ),
                        Cita(
                            id = 2,
                            clienteId = usuario?.id ?: 1,
                            servicioId = 2,
                            servicioTitulo = stringResource(id = R.string.service_installation),
                            fecha = "10/02/2024",
                            hora = "14:00",
                            direccion = "Calle Falsa 456",
                            notas = "Tablero nuevo",
                            estado = "pendiente",
                            total = 120.0
                        )
                    ),
                    key = { it.id }
                ) { cita ->
                    CitaCard(cita = cita)
                }
            }
        }
    }
}

@Composable
private fun CitaCard(cita: Cita) {
    val cs = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            androidx.compose.foundation.layout.Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                Text(
                    text = cita.servicioTitulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = when (cita.estado) {
                        "pendiente" -> stringResource(id = R.string.status_pending)
                        "en_curso" -> stringResource(id = R.string.status_in_progress)
                        "completado" -> stringResource(id = R.string.status_completed)
                        "cancelado" -> stringResource(id = R.string.status_cancelled)
                        else -> cita.estado
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = when (cita.estado) {
                        "completado" -> androidx.compose.material3.Color(0xFF4CAF50)
                        "pendiente" -> androidx.compose.material3.Color(0xFFF9A825)
                        else -> cs.onSurfaceVariant
                    }
                )
            }
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(id = R.string.appointment_on, cita.fecha, cita.hora),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = stringResource(id = R.string.service_for, cita.servicioTitulo),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = stringResource(id = R.string.total, cita.total.toString()),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
