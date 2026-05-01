package com.sportclub.app.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTOs — objetos de transferencia de datos para la capa de red.
 * PROMPT v1.1 §3: "Separación obligatoria: Domain Models / Persistence Models / DTOs"
 *
 * Estos son los contratos JSON exactos del backend Node.js.
 * El mapeo DTO ↔ DomainModel ocurre en los repositorios.
 */

// ── Auth ──────────────────────────────────────────────────────────────────────

data class TokenRequest(
    @SerializedName("apiKey") val apiKey: String
)

data class TokenResponse(
    @SerializedName("ok")        val ok:        Boolean,
    @SerializedName("token")     val token:     String?,
    @SerializedName("expiresIn") val expiresIn: String?
)

// ── Stripe — create-session ───────────────────────────────────────────────────

data class CreateSessionRequest(
    @SerializedName("tipo")       val tipo:      String,   // "socio" | "nosocio"
    @SerializedName("entidadId")  val entidadId: Int,
    @SerializedName("nombre")     val nombre:    String,
    @SerializedName("email")      val email:     String?
)

data class CreateSessionResponse(
    @SerializedName("ok")        val ok:        Boolean,
    @SerializedName("sessionId") val sessionId: String,
    @SerializedName("url")       val url:       String
)

// ── Stripe — verify-session ───────────────────────────────────────────────────

data class VerifySessionResponse(
    @SerializedName("ok")              val ok:              Boolean,
    @SerializedName("pagado")          val pagado:          Boolean,
    @SerializedName("paymentIntentId") val paymentIntentId: String?,
    @SerializedName("estado")          val estado:          String
)

// ── Stripe — sync-socio ───────────────────────────────────────────────────────

data class SyncSocioRequest(
    @SerializedName("nroSocio")  val nroSocio:  Int,
    @SerializedName("nombre")    val nombre:    String,
    @SerializedName("apellido")  val apellido:  String,
    @SerializedName("dni")       val dni:       String,
    @SerializedName("email")     val email:     String?,
    @SerializedName("telefono")  val telefono:  String?
)
