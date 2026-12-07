package com.duocuc.pagoflex.data.remote.dto

data class ReporteRequestDTO(
    val idCompromiso: Long,
    val idMotivoReporte: Long,
    val comentario: String,
    val estado: String,
    val idAgente: Long,
    val respuesta: String
)
