package com.example.electricista.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.electricista.R
import com.example.electricista.data.model.Usuario
import com.example.electricista.viewmodel.AppViewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(
    usuario: Usuario?,
    onBack: () -> Unit,
    onLogout: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val cs = MaterialTheme.colorScheme
    val nombre = if (usuario?.nombre.isNotBlank() == true) usuario.nombre else "Usuario"
    val email = usuario?.email ?: ""
    val telefono = usuario?.telefono ?: ""
    val rol = usuario?.rol ?: ""
    val calificacion = usuario?.calificacion ?: 0f
    val trabajos = usuario?.trabajosCompletados ?: 0
    val miembroDesde = usuario?.miembroDesde ?: ""

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(id = R.string.profile_title)) },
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
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                colors = CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    androidx.compose.material3.Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = cs.primary
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = nombre,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = cs.onSurfaceVariant
                    )
                }
            }

            PerfilRow(icon = Icons.Default.Email, label = stringResource(id = R.string.email), value = email)
            PerfilRow(icon = Icons.Default.Phone, label = stringResource(id = R.string.phone), value = telefono)
            PerfilRow(
                icon = androidx.compose.material.icons.Icons.Default.Work,
                label = "Rol",
                value = if (rol == "electricista") stringResource(id = R.string.role_electrician) else stringResource(id = R.string.role_client)
            )
            PerfilRow(
                icon = androidx.compose.material.icons.Icons.Default.Star,
                label = stringResource(id = R.string.rating),
                value = "${calificacion.toString()} ★"
            )
            PerfilRow(
                icon = androidx.compose.material.icons.Icons.Default.CheckCircle,
                label = stringResource(id = R.string.jobs_completed),
                value = trabajos.toString()
            )
            PerfilRow(
                icon = androidx.compose.material.icons.Icons.Default.CalendarToday,
                label = stringResource(id = R.string.member_since),
                value = miembroDesde
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { /* editar perfil */ },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                colors = ButtonDefaults.outlinedButtonColors()
            ) {
                Text(text = stringResource(id = R.string.edit_profile))
            }

            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = cs.error,
                    border = ButtonDefaults.outlinedBorder(cs.error)
                )
            ) {
                Text(text = stringResource(id = R.string.logout), color = cs.error)
            }
        }
    }
}

@Composable
private fun PerfilRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    val cs = MaterialTheme.colorScheme
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        androidx.compose.material3.Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = cs.primary
        )
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(110.dp)
        )
        Text(text = value, style = MaterialTheme.typography.bodyMedium)
    }
}
