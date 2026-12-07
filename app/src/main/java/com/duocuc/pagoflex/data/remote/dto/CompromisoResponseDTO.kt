package com.duocuc.pagoflex.data.remote.dto

import java.time.LocalDate
import java.time.LocalDateTime

data class CompromisoResponseDTO(
    val compromisoId: Long,
    val folio: String,
    val usuarioId: Long,
    val empresaId: Long,
    val concepto: String,
    val monto: Int,
    val fechaVencimiento: LocalDate,
    val estado: String,
    val fechaRegistro: LocalDateTime
)
