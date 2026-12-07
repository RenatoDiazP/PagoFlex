package com.duocuc.pagoflex.data.remote.api

import com.duocuc.pagoflex.data.remote.dto.ReporteDTO
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface PagoFlexApi {
    @GET("api/reportes")
    suspend fun listarReportes(): List<ReporteDTO>

    @GET("api/reportes/{id}")
    suspend fun obtenerReporte(@Path("id") id: Long): ReporteDTO

    @POST("api/reportes")
    suspend fun crearReporte(@Body reporte: ReporteRequestDTO): ReporteDTO

    @PUT("api/reportes/{id}")
    suspend fun actualizarReporte(@Path("id") id: Long, @Body reporte: ReporteRequestDTO): ReporteDTO

    @DELETE("api/reportes/{id}")
    suspend fun eliminarReporte(@Path("id") id: Long)
}