package com.example.electricista.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.electricista.data.model.Cita
import kotlinx.coroutines.flow.Flow

@Dao
interface CitaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(cita: Cita): Long

    @Query("SELECT * FROM citas WHERE clienteId = :clienteId ORDER BY fecha DESC, hora DESC")
    fun obtenerPorCliente(clienteId: Int): Flow<List<Cita>>

    @Query("UPDATE citas SET estado = :estado WHERE id = :id")
    suspend fun actualizarEstado(id: Int, estado: String)

    @Query("DELETE FROM citas")
    suspend fun borrarTodos()
}
