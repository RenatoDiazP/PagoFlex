package com.duocuc.pagoflex.data.remote.dto

data class ReporteDTO(
    val reporteId: Long,
    val usuarioId: Long,
    val descripcion: String,
    val estado: String,
    val fechaRegistro: String
)
