package com.example.electricista.ui.nav

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.electricista.R
import com.example.electricista.data.ElectricistaDatabase
import com.example.electricista.ui.theme.AppTheme
import com.example.electricista.ui.view.LoginScreen
import com.example.electricista.ui.view.RegistroScreen
import com.example.electricista.ui.view.HomeScreen
import com.example.electricista.ui.view.ServiciosScreen
import com.example.electricista.ui.view.AgendarScreen
import com.example.electricista.ui.view.HistorialScreen
import com.example.electricista.ui.view.PerfilScreen
import com.example.electricista.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElectricistaNavGraph(
    database: ElectricistaDatabase
) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    val viewModel: AppViewModel = hiltViewModel()

    LaunchedEffect(viewModel.usuarioLogueado) {
        if (viewModel.usuarioLogueado == null) {
            navController.popBackStack()
            navController.navigate("login") {
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    AppTheme {
        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = "login",
                modifier = Modifier.padding(padding)
            ) {
                composable("login") {
                    LoginScreen(
                        onLoginSuccess = { navController.navigate("home") },
                        onGoRegister = { navController.navigate("registro") }
                    )
                }
                composable("registro") {
                    RegistroScreen(
                        onRegisterSuccess = { navController.navigate("home") },
                        onGoLogin = { navController.popBackStack() }
                    )
                }
                composable("home") {
                    HomeScreen(
                        usuario = viewModel.usuarioLogueado,
                        onNewAppointment = { navController.navigate("agendar") },
                        onMyAppointments = { navController.navigate("historial") },
                        onLogout = {
                            viewModel.logout()
                            navController.navigate("login") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onViewServices = { navController.navigate("servicios") }
                    )
                }
                composable("servicios") {
                    ServiciosScreen(
                        onBack = { navController.popBackStack() },
                        onBook = { servicio ->
                            navController.navigate("agendar?servicioId=${servicio.id}&servicioTitulo=${servicio.titulo}&precio=${servicio.precioDesde}")
                        }
                    )
                }
                composable("agendar") { backStackEntry ->
                    val servicioId = backStackEntry.arguments?.getInt("servicioId") ?: 0
                    val servicioTitulo = backStackEntry.arguments?.getString("servicioTitulo") ?: ""
                    val precio = backStackEntry.arguments?.getDouble("precio") ?: 0.0
                    AgendarScreen(
                        usuario = viewModel.usuarioLogueado,
                        servicioId = servicioId,
                        servicioTitulo = servicioTitulo,
                        precioDesde = precio,
                        onBooked = {
                            navController.popBackStack()
                            navController.navigate("home")
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable("historial") {
                    HistorialScreen(
                        usuario = viewModel.usuarioLogueado,
                        onBack = { navController.popBackStack() }
                    )
                }
                composable("perfil") {
                    PerfilScreen(
                        usuario = viewModel.usuarioLogueado,
                        onBack = { navController.popBackStack() },
                        onLogout = {
                            viewModel.logout()
                            navController.navigate("login") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        }
    }
}
