package com.example.electricista.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "usuarios")
@Parcelize
data class Usuario(
    @PrimaryKey val id: Int = 0,
    val nombre: String,
    val email: String,
    val telefono: String,
    val rol: String, // "cliente" | "electricista"
    val calificacion: Float = 0f,
    val trabajosCompletados: Int = 0,
    val miembroDesde: String = ""
) : Parcelable
