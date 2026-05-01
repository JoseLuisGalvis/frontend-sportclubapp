package com.sportclub.app.data.remote.api

import com.sportclub.app.data.remote.dto.CreateSessionRequest
import com.sportclub.app.data.remote.dto.CreateSessionResponse
import com.sportclub.app.data.remote.dto.SyncSocioRequest
import com.sportclub.app.data.remote.dto.TokenRequest
import com.sportclub.app.data.remote.dto.TokenResponse
import com.sportclub.app.data.remote.dto.VerifySessionResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * SportClubApi — contrato Retrofit para el backend Node.js.
 *
 * PROMPT v1.1 §6 + C-01 fix: el JWT se inyecta automáticamente
 * por AuthInterceptor en cada request. Los endpoints protegidos
 * no necesitan pasar el token manualmente.
 *
 * Endpoints:
 *   POST /api/auth/token          → obtener JWT (público)
 *   POST /api/stripe/create-session → crear sesión Stripe (protegido)
 *   GET  /api/stripe/verify-session → verificar pago (protegido)
 *   POST /api/stripe/sync-socio   → sincronizar con MongoDB (protegido)
 */
interface SportClubApi {

    // ── Auth — público, sin JWT ───────────────────────────────────────────────
    @POST("auth/token")
    suspend fun fetchToken(@Body request: TokenRequest): Response<TokenResponse>

    // ── Stripe — protegidos por JWT (AuthInterceptor lo inyecta) ─────────────
    @POST("stripe/create-session")
    suspend fun createSession(@Body request: CreateSessionRequest): Response<CreateSessionResponse>

    @GET("stripe/verify-session/{sessionId}")
    suspend fun verifySession(@Path("sessionId") sessionId: String): Response<VerifySessionResponse>

    @POST("stripe/sync-socio")
    suspend fun syncSocio(@Body request: SyncSocioRequest): Response<Unit>
}
