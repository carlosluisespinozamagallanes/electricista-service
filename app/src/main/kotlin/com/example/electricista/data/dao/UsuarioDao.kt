package com.example.electricista.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.electricista.data.model.Usuario

@Dao
interface UsuarioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(usuario: Usuario): Long

    @Query("SELECT * FROM usuarios WHERE email = :email LIMIT 1")
    suspend fun obtenerPorEmail(email: String): Usuario?

    @Query("SELECT * FROM usuarios WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): Usuario?

    @Query("UPDATE usuarios SET calificacion = :calificacion, trabajosCompletados = :trabajos WHERE id = :id")
    suspend fun actualizarCalificacion(id: Int, calificacion: Float, trabajos: Int)

    @Query("DELETE FROM usuarios")
    suspend fun borrarTodos()
}
