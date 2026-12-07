package com.duocuc.pagoflex.data.remote.dto

import java.time.LocalDate
import java.time.LocalDateTime

data class CompromisoRequestDTO(
    val usuarioId: Long,
    val empresaId: Long,
    val concepto: String,
    val numeroCuotas: Int,
    val totalCuotas: Int,
    val monto: Int,
    val fechaVencimiento: LocalDate,
    val recargoAplicado: Int,
    val ejecutivoId: Long
)
