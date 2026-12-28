package com.example.electricista.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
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
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings

@Composable
fun HomeScreen(
    usuario: Usuario?,
    onNewAppointment: () -> Unit,
    onMyAppointments: () -> Unit,
    onLogout: () -> Unit,
    onViewServices: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val cs = MaterialTheme.colorScheme
    val welcomeText = if (usuario?.nombre.isNotBlank() == true) {
        stringResource(id = R.string.welcome, usuario.nombre)
    } else {
        stringResource(id = R.string.welcome, "Usuario")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(id = R.string.home_title)) },
                colors = MaterialTheme.topAppBarColors(),
                modifier = Modifier.fillMaxWidth()
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = welcomeText,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)
            ) {
                HomeActionCard(
                    icon = ImageVector = Icons.Default.CalendarToday,
                    label = stringResource(id = R.string.new_appointment),
                    onClick = onNewAppointment
                )
                Spacer(modifier = Modifier.width(8.dp))
                HomeActionCard(
                    icon = ImageVector = Icons.Default.List,
                    label = stringResource(id = R.string.my_appointments),
                    onClick = onMyAppointments
                )
                Spacer(modifier = Modifier.width(8.dp))
                HomeActionCard(
                    icon = ImageVector = Icons.Default.Settings,
                    label = stringResource(id = R.string.profile_title),
                    onClick = { /* navegar a perfil */ }
                )
            }

            Text(
                text = stringResource(id = R.string.quick_services),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                state = rememberLazyListState()
            ) {
                items(
                    items = listOf(
                        stringResource(id = R.string.service_repair),
                        stringResource(id = R.string.service_installation),
                        stringResource(id = R.string.service_maintenance),
                        stringResource(id = R.string.service_inspection)
                    )
                ) { servicio ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest)
                    ) {
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = servicio, style = MaterialTheme.typography.bodyLarge)
                            Spacer(modifier = Modifier.width(8.dp))
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = stringResource(id = R.string.price_from, "25"),
                                style = MaterialTheme.typography.bodyMedium,
                                color = cs.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onViewServices,
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cs.primary)
            ) {
                Text(text = stringResource(id = R.string.see_all))
            }
        }
    }
}

@Composable
private fun HomeActionCard(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    val cs = androidx.compose.material3.MaterialTheme.colorScheme
    Card(
        modifier = Modifier.weight(1f),
        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = cs.surfaceContainerHighest),
        onClick = onClick
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = androidx.compose.foundation.layout.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = cs.primary
            )
            androidx.compose.material3.Text(
                text = label,
                style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
