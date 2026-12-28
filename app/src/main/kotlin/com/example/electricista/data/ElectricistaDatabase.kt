package com.example.electricista.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.electricista.data.dao.CitaDao
import com.example.electricista.data.dao.ServicioDao
import com.example.electricista.data.dao.UsuarioDao
import com.example.electricista.data.model.Cita
import com.example.electricista.data.model.Servicio
import com.example.electricista.data.model.Usuario
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Database(
    entities = [Usuario::class, Servicio::class, Cita::class],
    version = 1,
    exportSchema = false
)
abstract class ElectricistaDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun servicioDao(): ServicioDao
    abstract fun citaDao(): CitaDao

    companion object {
        @Volatile
        private var INSTANCE: ElectricistaDatabase? = null

        fun getDatabase(context: Context): ElectricistaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ElectricistaDatabase::class.java,
                    "electricista_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        suspend fun inicializarDatosPredeterminados(context: Context) {
            val db = withContext(Dispatchers.IO) {
                try {
                    getDatabase(context.applicationContext)
                } catch (e: Exception) {
                    throw RuntimeException("No se pudo inicializar la base de datos", e)
                }
            }

            val usuarioDao = db.usuarioDao()
            val servicioDao = db.servicioDao()
            val citaDao = db.citaDao()

            // Solo sembrar si está vacía
            if (withContext(Dispatchers.IO) { usuarioDao.obtenerPorEmail("cliente@demo.com") } == null) {
                withContext(Dispatchers.IO) {
                    usuarioDao.insertar(
                        Usuario(
                            id = 1,
                            nombre = "Cliente Demo",
                            email = "cliente@demo.com",
                            telefono = "099 999 999",
                            rol = "cliente",
                            calificacion = 0f,
                            trabajosCompletados = 0,
                            miembroDesde = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                                .format(java.util.Date())
                        )
                    )
                    usuarioDao.insertar(
                        Usuario(
                            id = 2,
                            nombre = "Carlos el Electricista",
                            email = "electricista@demo.com",
                            telefono = "098 888 888",
                            rol = "electricista",
                            calificacion = 4.8f,
                            trabajosCompletados = 42,
                            miembroDesde = "01/01/2023"
                        )
                    )

                    servicioDao.insertarTodos(listOf(
                        Servicio(
                            id = 1,
                            titulo = "Reparación de cortocircuito",
                            descripcion = "Detección y reparación de fallas eléctricas en el hogar.",
                            precioDesde = 25.0,
                            duracionMinutos = 60,
                            categoria = "Reparación",
                            imagenUrl = ""
                        ),
                        Servicio(
                            id = 2,
                            titulo = "Instalación de tablero eléctrico",
                            descripcion = "Instalación completa de tablero con disyuntores.",
                            precioDesde = 120.0,
                            duracionMinutos = 180,
                            categoria = "Instalación",
                            imagenUrl = ""
                        ),
                        Servicio(
                            id = 3,
                            titulo = "Mantenimiento preventivo",
                            descripcion = "Revisión general de cableado y contactos.",
                            precioDesde = 40.0,
                            duracionMinutos = 90,
                            categoria = "Mantenimiento",
                            imagenUrl = ""
                        ),
                        Servicio(
                            id = 4,
                            titulo = "Cambio de enchufes y switches",
                            descripcion = "Reemplazo de tomas de corriente y interruptores dañados.",
                            precioDesde = 15.0,
                            duracionMinutos = 45,
                            categoria = "Reparación",
                            imagenUrl = ""
                        ),
                        Servicio(
                            id = 5,
                            titulo = "Inspección de seguridad eléctrica",
                            descripcion = "Certificación de instalaciones residenciales.",
                            precioDesde = 60.0,
                            duracionMinutos = 120,
                            categoria = "Inspección",
                            imagenUrl = ""
                        )
                    ))
                    citaDao.insertar(
                        Cita(
                            id = 1,
                            clienteId = 1,
                            servicioId = 1,
                            servicioTitulo = "Reparación de cortocircuito",
                            fecha = "15/01/2024",
                            hora = "10:00",
                            direccion = "Av. Siempre Viva 123",
                            notas = "Falla en la cocina",
                            estado = "completado",
                            total = 25.0
                        )
                    )
                }
            }
        }
    }
}
