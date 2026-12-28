package com.example.electricista.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.electricista.R
import com.example.electricista.data.model.Usuario
import com.example.electricista.viewmodel.AppViewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgendarScreen(
    usuario: Usuario?,
    servicioId: Int = 0,
    servicioTitulo: String = "",
    precioDesde: Double = 0.0,
    onBooked: () -> Unit,
    onBack: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val fecha by remember { mutableStateOf("") }
    val hora by remember { mutableStateOf("") }
    val direccion by remember { mutableStateOf("") }
    val notas by remember { mutableStateOf("") }
    val mensaje by remember { mutableStateOf("") }
    val exito by remember { mutableStateOf(false) }

    val cs = MaterialTheme.colorScheme
    val lblDate = stringResource(id = R.string.select_date)
    val lblTime = stringResource(id = R.string.select_time)
    val lblAddress = stringResource(id = R.string.address)
    val lblNotes = stringResource(id = R.string.notes)
    val btnConfirm = stringResource(id = R.string.confirm_book)
    val msgSuccess = stringResource(id = R.string.book_success)
    val msgError = stringResource(id = R.string.book_error)
    val errRequired = stringResource(id = R.string.error_required)

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TopAppBar(
            title = { Text(text = stringResource(id = R.string.appointment_title)) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null)
                }
            },
            colors = MaterialTheme.topAppBarColors()
        )

        if (servicioTitulo.isNotBlank()) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest)
            ) {
                androidx.compose.foundation.layout.Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = servicioTitulo,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = stringResource(id = R.string.price_from, precioDesde.toString()),
                        style = MaterialTheme.typography.bodyMedium,
                        color = cs.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        RowSelector(
            label = lblDate,
            value = fecha,
            icon = Icons.Default.CalendarToday,
            onClick = { fecha = "15/01/2024" }
        )

        RowSelector(
            label = lblTime,
            value = hora,
            icon = Icons.Default.AccessTime,
            onClick = { hora = "10:00" }
        )

        TextField(
            value = direccion,
            onValueChange = { direccion = it },
            label = { Text(text = lblAddress) },
            placeholder = { Text(text = stringResource(id = R.string.address_hint)) },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        TextField(
            value = notas,
            onValueChange = { notas = it },
            label = { Text(text = lblNotes) },
            placeholder = { Text(text = stringResource(id = R.string.notes_hint)) },
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)
        )

        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                style = MaterialTheme.typography.bodyMedium,
                color = if (exito) cs.primary else cs.error,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        Button(
            onClick = {
                if (fecha.isBlank() || hora.isBlank() || direccion.isBlank()) {
                    mensaje = errRequired
                    exito = false
                } else {
                    val ok = viewModel.agendarCita(
                        clienteId = usuario?.id ?: 1,
                        servicioId = servicioId,
                        servicioTitulo = servicioTitulo,
                        fecha = fecha,
                        hora = hora,
                        direccion = direccion,
                        notas = notas,
                        total = precioDesde
                    )
                    if (ok) {
                        mensaje = msgSuccess
                        exito = true
                        onBooked()
                    } else {
                        mensaje = msgError
                        exito = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = cs.primary)
        ) {
            Text(text = btnConfirm)
        }
    }
}

@Composable
private fun RowSelector(
    label: String,
    value: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest),
        onClick = onClick
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
            Text(text = label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))
            Text(text = if (value.isBlank()) "—" else value, style = MaterialTheme.typography.bodyMedium)
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = cs.onSurface.copy(alpha = 0.38f)
            )
        }
    }
}
