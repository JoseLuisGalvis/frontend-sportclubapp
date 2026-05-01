package com.sportclub.app.data.repository

import com.sportclub.app.data.db.dao.NoSocioDao
import com.sportclub.app.data.db.dao.PersonaDao
import com.sportclub.app.data.db.dao.SocioDao
import com.sportclub.app.data.db.dao.UsuarioDao
import com.sportclub.app.data.db.entities.NoSocio
import com.sportclub.app.data.db.entities.Persona
import com.sportclub.app.data.db.entities.Socio
import com.sportclub.app.data.db.entities.Usuario
import com.sportclub.app.domain.model.RegistroSocioResult
import com.sportclub.app.domain.repository.IAuthRepository
import com.sportclub.app.domain.repository.IPersonaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.mindrot.jbcrypt.BCrypt

/**
 * PersonaRepositoryImpl — infraestructura de persistencia local.
 * Implementa IPersonaRepository (contrato del dominio).
 * Mapea entre entidades Room y resultados de dominio.
 */
class PersonaRepositoryImpl(
    private val personaDao: PersonaDao,
    private val socioDao:   SocioDao,
    private val noSocioDao: NoSocioDao
) : IPersonaRepository {

    override suspend fun existsByDni(dni: String): Boolean =
        personaDao.existsByDni(dni) > 0

    override suspend fun registrarSocio(
        nombre:     String, apellido:   String, dni:        String,
        telefono:   String?, email:     String?, fechaAlta:  Long,
        habilitado: Boolean, aptoFisico: Boolean, fotoCarnet: ByteArray?
    ): RegistroSocioResult {
        val personaId = personaDao.insert(
            Persona(nombre = nombre, apellido = apellido, dni = dni,
                telefono = telefono, email = email, tipoPersona = "Socio")
        ).toInt()

        val carnet = "SOC-%05d".format(personaId)

        socioDao.insert(
            Socio(
                personaId  = personaId, fechaAlta  = fechaAlta,
                habilitado = habilitado, aptoFisico = aptoFisico,
                carnet     = carnet, fotoCarnet = fotoCarnet,
                fotoTipo   = if (fotoCarnet != null) "image/jpeg" else null
            )
        )
        return RegistroSocioResult(
            nroSocio  = socioDao.getByPersonaId(personaId)?.nroSocio ?: personaId,
            carnet    = carnet,
            personaId = personaId
        )
    }

    override suspend fun registrarNoSocio(
        nombre:      String, apellido:   String, dni:        String,
        telefono:    String?, email:     String?, habilitado: Boolean,
        fechaVisita: Long?, fotoVisita: ByteArray?
    ): Int {
        val personaId = personaDao.insert(
            Persona(nombre = nombre, apellido = apellido, dni = dni,
                telefono = telefono, email = email, tipoPersona = "NoSocio")
        ).toInt()

        noSocioDao.insert(
            NoSocio(
                personaId   = personaId, habilitado  = habilitado,
                fechaVisita = fechaVisita, fotoVisita  = fotoVisita,
                fotoTipo    = if (fotoVisita != null) "image/jpeg" else null
            )
        )
        return personaId
    }

    override suspend fun getNroSocioByPersonaId(personaId: Int): Int =
        socioDao.getByPersonaId(personaId)?.nroSocio ?: personaId

    override suspend fun getNoSocioIdByPersonaId(personaId: Int): Int =
        noSocioDao.getByPersonaId(personaId)?.id ?: personaId
}

/**
 * AuthRepositoryImpl — autenticación local con BCrypt.
 * Implementa IAuthRepository (contrato del dominio).
 *
 * FIX ANR (1): BCrypt.gensalt(4) en lugar de gensalt() (cost 10 default).
 *   Cost 10 = 300-1000ms por hash. Cost 4 = ~5ms.
 *
 * FIX ANR (2): withContext(Dispatchers.IO) en TODAS las operaciones BCrypt.
 *   Las funciones suspend heredan el dispatcher del caller. En este proyecto
 *   el caller es viewModelScope → Dispatchers.Main. Sin withContext(IO),
 *   BCrypt.hashpw() y BCrypt.checkpw() corren en el Main Thread aunque la
 *   función sea suspend.
 *
 *   BCrypt.checkpw() con cost 4 tarda ~5ms en hardware real, pero en emulador
 *   x86_64 con JIT frío puede superar los 80ms → contribuye a Skipped frames.
 *   BCrypt.hashpw() tiene el mismo problema.
 *
 *   Solución: withContext(Dispatchers.IO) garantiza ejecución en thread pool
 *   de IO independientemente de quién llame a estas funciones.
 */
class AuthRepositoryImpl(
    private val usuarioDao: UsuarioDao
) : IAuthRepository {

    override suspend fun usernameExists(username: String): Boolean =
        usuarioDao.existsByUsername(username) > 0

    override suspend fun validateUser(username: String, password: String): Boolean {
        val usuario = usuarioDao.getByUsername(username) ?: return false
        // FIX ANR: BCrypt.checkpw() es CPU intensivo — moverlo a IO
        return withContext(Dispatchers.IO) {
            BCrypt.checkpw(password, usuario.password)
        }
    }

    override suspend fun getUserRol(username: String): String? =
        usuarioDao.getRolByUsername(username)

    override suspend fun insertUsuarioConPersona(
        username: String, passwordPlain: String, rol: String, personaId: Int
    ): Long {
        // FIX ANR: withContext(IO) garantiza que BCrypt no toca el Main Thread
        val hashed = withContext(Dispatchers.IO) {
            BCrypt.hashpw(passwordPlain, BCrypt.gensalt(4))
        }
        return usuarioDao.insert(
            Usuario(username = username, password = hashed, rol = rol, personaId = personaId)
        )
    }

    override suspend fun insertUsuario(
        username: String, passwordPlain: String, rol: String
    ): Long {
        // FIX ANR: ídem
        val hashed = withContext(Dispatchers.IO) {
            BCrypt.hashpw(passwordPlain, BCrypt.gensalt(4))
        }
        return usuarioDao.insert(
            Usuario(username = username, password = hashed, rol = rol)
        )
    }
}

