package com.sportclub.app.domain.repository

import com.sportclub.app.domain.model.NoSocioDomain
import com.sportclub.app.domain.model.PaymentSession
import com.sportclub.app.domain.model.RegistroSocioResult
import com.sportclub.app.domain.model.SocioDomain

/**
 * Interfaces de repositorio — contratos definidos en el dominio.
 * PROMPT v1.1 §2.2: "Interfaces de repositorio deben estar en el dominio."
 * PROMPT v1.1 §9: "Interfaces definidas en dominio, implementaciones en infraestructura."
 *
 * Las implementaciones viven en data/repository/ (infraestructura).
 */

// ─── Personas / Socios ────────────────────────────────────────────────────────

interface IPersonaRepository {
    suspend fun existsByDni(dni: String): Boolean
    suspend fun registrarSocio(
        nombre:     String,
        apellido:   String,
        dni:        String,
        telefono:   String?,
        email:      String?,
        fechaAlta:  Long,
        habilitado: Boolean,
        aptoFisico: Boolean,
        fotoCarnet: ByteArray?
    ): RegistroSocioResult
    suspend fun registrarNoSocio(
        nombre:      String,
        apellido:    String,
        dni:         String,
        telefono:    String?,
        email:       String?,
        habilitado:  Boolean,
        fechaVisita: Long?,
        fotoVisita:  ByteArray?
    ): Int
    suspend fun getNroSocioByPersonaId(personaId: Int): Int
    suspend fun getNoSocioIdByPersonaId(personaId: Int): Int
}

// ─── Autenticación local ──────────────────────────────────────────────────────

interface IAuthRepository {
    suspend fun usernameExists(username: String): Boolean
    suspend fun validateUser(username: String, password: String): Boolean
    suspend fun getUserRol(username: String): String?
    suspend fun insertUsuarioConPersona(
        username:     String,
        passwordPlain: String,
        rol:          String,
        personaId:    Int
    ): Long
    suspend fun insertUsuario(username: String, passwordPlain: String, rol: String): Long
}

// ─── Pagos Stripe (gateway remoto) ───────────────────────────────────────────

interface IPaymentRepository {
    suspend fun crearSesionSocio(nroSocio: Int, nombre: String, email: String?): Result<PaymentSession>
    suspend fun crearSesionNoSocio(idNoSocio: Int, nombre: String, email: String?): Result<PaymentSession>
    suspend fun verificarPago(sessionId: String): Result<String?>
    suspend fun sincronizarSocio(
        nroSocio: Int, nombre: String, apellido: String,
        dni: String, email: String?, telefono: String?
    ): Result<Unit>
    suspend fun marcarPagoSocioCompletado(nroSocio: Int, paymentIntentId: String)
    suspend fun marcarPagoNoSocioCompletado(idNoSocio: Int, paymentIntentId: String)
    suspend fun marcarPagoLocal(nroSocio: Int)
}

// ─── Token JWT (sesión remota) ────────────────────────────────────────────────

interface ISessionRepository {
    suspend fun fetchJwtToken(): Result<String>
    fun getStoredToken(): String?
    fun storeToken(token: String)   // FIX ANR: persiste token desde AuthInterceptor sin runBlocking
    fun clearToken()
}