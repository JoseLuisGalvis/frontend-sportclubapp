package com.sportclub.app.data.repository

import com.sportclub.app.data.db.dao.NoSocioDao
import com.sportclub.app.data.db.dao.PersonaDao
import com.sportclub.app.data.db.dao.SocioDao
import com.sportclub.app.data.db.entities.NoSocio
import com.sportclub.app.data.db.entities.Persona
import com.sportclub.app.data.db.entities.Socio

class PersonaRepository(
    private val personaDao: PersonaDao,
    private val socioDao: SocioDao,
    private val noSocioDao: NoSocioDao
) {

    suspend fun existsByDni(dni: String): Boolean =
        personaDao.existsByDni(dni) > 0

    suspend fun registrarSocio(
        nombre: String, apellido: String, dni: String,
        telefono: String?, email: String?,
        fechaAlta: Long, habilitado: Boolean, aptoFisico: Boolean,
        fotoCarnet: ByteArray? = null   // GAP 5: foto carnet desde cámara o galería
    ): Pair<Int, String> {
        val personaId = personaDao.insert(
            Persona(nombre = nombre, apellido = apellido, dni = dni,
                    telefono = telefono, email = email, tipoPersona = "Socio")
        ).toInt()

        val carnet = "SOC-%05d".format(personaId)

        socioDao.insert(
            Socio(
                personaId  = personaId,
                fechaAlta  = fechaAlta,
                habilitado = habilitado,
                aptoFisico = aptoFisico,
                carnet     = carnet,
                fotoCarnet = fotoCarnet,   // persiste la foto en Room (BLOB)
                fotoTipo   = if (fotoCarnet != null) "image/jpeg" else null
            )
        )
        return Pair(personaId, carnet)
    }

    suspend fun registrarNoSocio(
        nombre: String, apellido: String, dni: String,
        telefono: String?, email: String?,
        habilitado: Boolean, fechaVisita: Long?,
        fotoVisita: ByteArray? = null   // GAP 5: foto para pase diario
    ): Int {
        val personaId = personaDao.insert(
            Persona(nombre = nombre, apellido = apellido, dni = dni,
                    telefono = telefono, email = email, tipoPersona = "NoSocio")
        ).toInt()

        noSocioDao.insert(
            NoSocio(
                personaId  = personaId,
                habilitado = habilitado,
                fechaVisita = fechaVisita,
                fotoVisita  = fotoVisita,
                fotoTipo    = if (fotoVisita != null) "image/jpeg" else null
            )
        )
        return personaId
    }

    suspend fun getNroSocioByPersonaId(personaId: Int): Int =
        socioDao.getByPersonaId(personaId)?.nroSocio ?: personaId

    suspend fun getNoSocioIdByPersonaId(personaId: Int): Int =
        noSocioDao.getByPersonaId(personaId)?.id ?: personaId

    suspend fun countSocios(): Int   = socioDao.count()
    suspend fun countNoSocios(): Int = noSocioDao.count()
}
