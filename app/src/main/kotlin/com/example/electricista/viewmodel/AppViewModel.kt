package com.example.electricista.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.electricista.data.ElectricistaDatabase
import com.example.electricista.data.model.Cita
import com.example.electricista.data.model.Servicio
import com.example.electricista.data.model.Usuario
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AppViewModel(private val database: ElectricistaDatabase) : ViewModel() {

    // --- Autenticación ---
    var usuarioLogueado: Usuario? = null
        private set

    fun login(email: String, password: String): Boolean {
        // Demo: aceptar cualquier email con contraseña >= 6
        if (email.isNotEmpty() && password.length >= 6) {
            val u = database.usuarioDao().obtenerPorEmail(email)
            if (u != null) {
                usuarioLogueado = u
                return true
            }
            // Crear cliente demo si no existe y coincide con cliente@demo.com
            if (email == "cliente@demo.com") {
                viewModelScope.launch {
                    database.usuarioDao().insertar(
                        Usuario(
                            id = 1,
                            nombre = "Cliente Demo",
                            email = email,
                            telefono = "099 999 999",
                            rol = "cliente",
                            calificacion = 0f,
                            trabajosCompletados = 0,
                            miembroDesde = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                .format(Date())
                        )
                    )
                }
                usuarioLogueado = Usuario(
                    id = 1,
                    nombre = "Cliente Demo",
                    email = email,
                    telefono = "099 999 999",
                    rol = "cliente"
                )
                return true
            }
        }
        return false
    }

    fun registrar(
        nombre: String,
        email: String,
        telefono: String,
        rol: String,
        password: String
    ): Boolean {
        if (nombre.isBlank() || email.isBlank() || telefono.isBlank() || password.length < 6) {
            return false
        }
        val existente = database.usuarioDao().obtenerPorEmail(email)
        if (existente != null) {
            return false
        }
        viewModelScope.launch {
            database.usuarioDao().insertar(
                Usuario(
                    id = 0,
                    nombre = nombre,
                    email = email,
                    telefono = telefono,
                    rol = rol,
                    calificacion = 0f,
                    trabajosCompletados = 0,
                    miembroDesde = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        .format(Date())
                )
            )
        }
        usuarioLogueado = Usuario(
            id = 0,
            nombre = nombre,
            email = email,
            telefono = telefono,
            rol = rol
        )
        return true
    }

    fun logout() {
        usuarioLogueado = null
    }

    // --- Servicios ---
    var servicios: List<Servicio> = emptyList()
        private set

    fun cargarServicios() {
        // Se observa vía Flow en la UI
    }

    // --- Citas ---
    var citas: List<Cita> = emptyList()
        private set

    fun agendarCita(
        clienteId: Int,
        servicioId: Int,
        servicioTitulo: String,
        fecha: String,
        hora: String,
        direccion: String,
        notas: String,
        total: Double
    ): Boolean {
        if (direccion.isBlank()) return false
        val cita = Cita(
            id = 0,
            clienteId = clienteId,
            servicioId = servicioId,
            servicioTitulo = servicioTitulo,
            fecha = fecha,
            hora = hora,
            direccion = direccion,
            notas = notas,
            estado = "pendiente",
            total = total
        )
        viewModelScope.launch {
            database.citaDao().insertar(cita)
        }
        return true
    }

    fun actualizarEstadoCita(id: Int, estado: String) {
        viewModelScope.launch {
            database.citaDao().actualizarEstado(id, estado)
        }
    }

    companion object {
        private const val DB_NAME = "electricista_db"
    }
}
