package com.example.electricista.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.electricista.data.model.Servicio
import kotlinx.coroutines.flow.Flow

@Dao
interface ServicioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(servicio: Servicio): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(servicios: List<Servicio>)

    @Query("SELECT * FROM servicios ORDER BY categoria, titulo")
    fun obtenerTodos(): Flow<List<Servicio>>

    @Query("SELECT * FROM servicios WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): Servicio?

    @Query("DELETE FROM servicios")
    suspend fun borrarTodos()
}
