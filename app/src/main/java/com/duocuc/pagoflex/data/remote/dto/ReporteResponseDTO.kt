package com.duocuc.pagoflex.data.remote.dto

data class ReporteResponseDTO(
    val reporteId: Long,
    val usuarioId: Long,
    val descripcion: String,
    val estado: String,
    val fechaRegistro: String
)
