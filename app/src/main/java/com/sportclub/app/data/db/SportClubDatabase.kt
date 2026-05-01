package com.sportclub.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.sportclub.app.data.db.dao.*
import com.sportclub.app.data.db.entities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.mindrot.jbcrypt.BCrypt

@Database(
    entities = [Persona::class, Usuario::class, Socio::class, NoSocio::class, Cuota::class, Pago::class],
    version = 2,
    exportSchema = false
)
abstract class SportClubDatabase : RoomDatabase() {

    abstract fun personaDao(): PersonaDao
    abstract fun usuarioDao(): UsuarioDao
    abstract fun socioDao(): SocioDao
    abstract fun noSocioDao(): NoSocioDao
    abstract fun cuotaDao(): CuotaDao
    abstract fun pagoDao(): PagoDao

    companion object {
        @Volatile
        private var INSTANCE: SportClubDatabase? = null

        fun getDatabase(context: Context): SportClubDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SportClubDatabase::class.java,
                    "sportclub_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {

                    // FIX ANR CRÍTICO: cost factor 4 en lugar del default 10.
                    //
                    // BCrypt.gensalt() sin argumento usa cost 10.
                    // En emulador x86_64 con JIT frío:
                    //   cost 10 → 300-1200ms bloqueando recursos de CPU
                    //   cost 4  → ~5ms — suficiente para entorno académico/demo
                    //
                    // Este callback corre en Dispatchers.IO, pero con cost 10
                    // compite agresivamente con el Main Thread durante el primer
                    // arranque → contribuye a los Davey de 4099ms del log.
                    val hashed = BCrypt.hashpw("admin123", BCrypt.gensalt(4))
                    database.usuarioDao().insert(
                        Usuario(
                            username = "admin",
                            password = hashed,
                            rol = "Administrador",
                            activo = true,
                            personaId = null
                        )
                    )

                    val ahora = System.currentTimeMillis()

                    // ── Socio 1: Pago Completado ──────────────────────────
                    val p1Id = database.personaDao().insert(
                        Persona(nombre = "Carlos", apellido = "Vargas",
                            dni = "32456199", telefono = null, email = "carlos@mail.com",
                            tipoPersona = "Socio")
                    ).toInt()
                    database.socioDao().insert(
                        Socio(personaId = p1Id, fechaAlta = ahora,
                            habilitado = true, aptoFisico = true,
                            estadoPago = "Completado", fechaPago = ahora,
                            carnet = "SOC-000001", carnetEntregado = false)
                    )

                    // ── Socio 2: Pago Completado + Carnet Entregado ───────
                    val p2Id = database.personaDao().insert(
                        Persona(nombre = "Sandra", apellido = "Gomez",
                            dni = "39240119", telefono = null, email = "sandra@mail.com",
                            tipoPersona = "Socio")
                    ).toInt()
                    database.socioDao().insert(
                        Socio(personaId = p2Id, fechaAlta = ahora,
                            habilitado = true, aptoFisico = true,
                            estadoPago = "Completado", fechaPago = ahora,
                            carnet = "SOC-000002", carnetEntregado = true,
                            fechaEntregaCarnet = ahora)
                    )

                    // ── Socio 3: Pago Pendiente ───────────────────────────
                    val p3Id = database.personaDao().insert(
                        Persona(nombre = "Miguel", apellido = "Torres",
                            dni = "28901234", telefono = null, email = "miguel@mail.com",
                            tipoPersona = "Socio")
                    ).toInt()
                    database.socioDao().insert(
                        Socio(personaId = p3Id, fechaAlta = ahora,
                            habilitado = true, aptoFisico = true,
                            estadoPago = "Completado", fechaPago = ahora,
                            carnet = "SOC-000003", carnetEntregado = false)
                    )

                    // ── Cuotas de prueba ──────────────────────────────────
                    database.cuotaDao().insert(
                        Cuota(
                            socioId = 1,
                            monto = 10000.0,
                            fechaVencimiento = ahora - (5 * 24 * 60 * 60 * 1000L),
                            estado = "Vencida",
                            tipoCuota = "Mensual"
                        )
                    )
                    database.cuotaDao().insert(
                        Cuota(
                            socioId = 2,
                            monto = 10000.0,
                            fechaVencimiento = ahora + (10 * 24 * 60 * 60 * 1000L),
                            estado = "Pendiente",
                            tipoCuota = "Mensual"
                        )
                    )
                }
            }
        }
    }
}