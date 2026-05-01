package com.sportclub.app.data.repository

import com.sportclub.app.data.db.dao.PersonaDao
import com.sportclub.app.data.db.dao.SocioDao
import com.sportclub.app.data.db.dao.UsuarioDao
import com.sportclub.app.data.db.entities.Usuario
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.mindrot.jbcrypt.BCrypt
import javax.inject.Inject
import javax.inject.Singleton

data class SocioConPersona(
    val nroSocio: Int,
    val nombre: String,
    val apellido: String,
    val dni: String,
    val email: String?,
    val telefono: String?,
    val estadoPago: String,
    val habilitado: Boolean,
    val carnet: String?,
    val carnetEntregado: Boolean,
    val fotoCarnet: ByteArray?
)

/**
 * AdminRepository — operaciones administrativas sobre usuarios y socios.
 *
 * FIX ANR (1): BCrypt.gensalt(4) — cost 10 default = 300-1000ms por hash.
 * FIX ANR (2): withContext(Dispatchers.IO) en actualizarAdministrador().
 *   BCrypt.hashpw() es CPU intensivo. Las funciones suspend heredan el
 *   dispatcher del caller. Sin withContext(IO), este hash corre en Main Thread
 *   cuando lo llama viewModelScope → contribuye a Skipped frames en CrudAdmin.
 */
@Singleton
class AdminRepository @Inject constructor(
    private val usuarioDao: UsuarioDao,
    private val socioDao: SocioDao,
    private val personaDao: PersonaDao
) {

    // ── Administradores ──────────────────────────────────────────────────────

    suspend fun getAdministradores(): List<Usuario> = usuarioDao.getAdministradores()

    suspend fun eliminarAdministrador(id: Int): Boolean {
        val count = usuarioDao.countAdministradores()
        if (count <= 1) return false
        usuarioDao.deleteById(id)
        return true
    }

    suspend fun actualizarAdministrador(id: Int, nuevoUsername: String, nuevaPassword: String?): Boolean {
        val usuario = usuarioDao.getById(id) ?: return false
        // FIX ANR: BCrypt.hashpw() en IO — no toca el Main Thread
        val passwordFinal = if (!nuevaPassword.isNullOrBlank())
            withContext(Dispatchers.IO) {
                BCrypt.hashpw(nuevaPassword, BCrypt.gensalt(4))
            }
        else
            usuario.password
        usuarioDao.update(usuario.copy(username = nuevoUsername, password = passwordFinal))
        return true
    }

    suspend fun usernameExisteExcluyendo(username: String, excludeId: Int): Boolean =
        usuarioDao.existsByUsernameExcluding(username, excludeId) > 0

    // ── Socios con datos de Persona ──────────────────────────────────────────

    suspend fun getSociosConPagoCompletado(): List<SocioConPersona> {
        val socios = socioDao.getSociosConPagoCompletado()
        return socios.mapNotNull { socio ->
            val persona = personaDao.getById(socio.personaId) ?: return@mapNotNull null
            SocioConPersona(
                nroSocio = socio.nroSocio,
                nombre = persona.nombre,
                apellido = persona.apellido,
                dni = persona.dni,
                email = persona.email,
                telefono = persona.telefono,
                estadoPago = socio.estadoPago,
                habilitado = socio.habilitado,
                carnet = socio.carnet,
                carnetEntregado = socio.carnetEntregado,
                fotoCarnet = socio.fotoCarnet
            )
        }
    }

    suspend fun getSocioConPersona(nroSocio: Int): SocioConPersona? {
        val socio = socioDao.getByNroSocio(nroSocio) ?: return null
        val persona = personaDao.getById(socio.personaId) ?: return null
        return SocioConPersona(
            nroSocio = socio.nroSocio,
            nombre = persona.nombre,
            apellido = persona.apellido,
            dni = persona.dni,
            email = persona.email,
            telefono = persona.telefono,
            estadoPago = socio.estadoPago,
            habilitado = socio.habilitado,
            carnet = socio.carnet,
            carnetEntregado = socio.carnetEntregado,
            fotoCarnet = socio.fotoCarnet
        )
    }

    suspend fun marcarCarnetEntregado(nroSocio: Int, codigo: String) {
        socioDao.marcarCarnetEntregado(nroSocio, codigo, System.currentTimeMillis())
    }

    // ── Reportes ─────────────────────────────────────────────────────────────

    suspend fun getAllSociosConPersona(): List<SocioConPersona> {
        val socios = socioDao.getAll()
        return socios.mapNotNull { socio ->
            val persona = personaDao.getById(socio.personaId) ?: return@mapNotNull null
            SocioConPersona(
                nroSocio = socio.nroSocio,
                nombre = persona.nombre,
                apellido = persona.apellido,
                dni = persona.dni,
                email = persona.email,
                telefono = persona.telefono,
                estadoPago = socio.estadoPago,
                habilitado = socio.habilitado,
                carnet = socio.carnet,
                carnetEntregado = socio.carnetEntregado,
                fotoCarnet = null
            )
        }
    }
}

