package com.example.electricista.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "servicios")
@Parcelize
data class Servicio(
    @PrimaryKey val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    val precioDesde: Double,
    val duracionMinutos: Int,
    val categoria: String,
    val imagenUrl: String = ""
) : Parcelable
