package com.example.electricista.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(
    tableName = "citas",
    foreignKeys = [
        ForeignKey(
            entity = Usuario::class,
            parentColumns = ["id"],
            childColumns = ["clienteId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("clienteId")]
)
@Parcelize
data class Cita(
    @PrimaryKey val id: Int = 0,
    val clienteId: Int,
    val servicioId: Int,
    val servicioTitulo: String,
    val fecha: String,
    val hora: String,
    val direccion: String,
    val notas: String = "",
    val estado: String = "pendiente", // pendiente | en_curso | completado | cancelado
    val total: Double = 0.0
) : Parcelable
