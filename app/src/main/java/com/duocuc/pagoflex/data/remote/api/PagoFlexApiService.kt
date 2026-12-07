package com.duocuc.pagoflex.data.remote.api

import com.duocuc.pagoflex.data.remote.dto.CompromisoRequestDTO
import com.duocuc.pagoflex.data.remote.dto.CompromisoResponseDTO
import com.duocuc.pagoflex.data.remote.dto.ReporteRequestDTO
import com.duocuc.pagoflex.data.remote.dto.ReporteResponseDTO
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface PagoFlexApi {
    // Reportes
    @GET("api/reportes")
    suspend fun listarReportes(): List<ReporteResponseDTO>

    @GET("api/reportes/{id}")
    suspend fun obtenerReporte(@Path("id") id: Long): ReporteResponseDTO

    @POST("api/reportes")
    suspend fun crearReporte(@Body reporte: ReporteRequestDTO): ReporteResponseDTO

    @PUT("api/reportes/{id}")
    suspend fun actualizarReporte(@Path("id") id: Long, @Body reporte: ReporteRequestDTO): ReporteResponseDTO

    @DELETE("api/reportes/{id}")
    suspend fun eliminarReporte(@Path("id") id: Long)

    // Compromisos

    @GET("api/compromisos")
    suspend fun listarCompromisos(): List<CompromisoResponseDTO>

    @GET("api/compromisos/{id}")
    suspend fun buscarCompromiso(@Path("id") id: Long): CompromisoResponseDTO

    @POST("api/compromisos")
    suspend fun crearCompromiso(@Body compromiso: CompromisoRequestDTO): CompromisoResponseDTO
    // Usuarios

    // Empresas
}